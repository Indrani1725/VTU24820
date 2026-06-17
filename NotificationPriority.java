import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

/**
 * NotificationPriority - Fetch and display top 10 unread notifications by priority
 * 
 * Features:
 * - Fetches notifications from API endpoint
 * - Filters unread notifications only
 * - Sorts by priority (Placement > Result > Event)
 * - Sorts by timestamp (newer first) within same priority
 * - Displays top 10 notifications
 * - Handles API failures gracefully
 * 
 * Beginner-friendly Java solution suitable for student interviews.
 */
public class NotificationPriority {
    
    // API endpoint URL - where notifications are fetched from
    private static final String API_URL = "http://4.224.186.213/evaluation-service/notifications";
    
    /**
     * Notification class represents a single notification
     * Contains: id, type, message, timestamp, and viewed status
     */
    static class Notification {
        String id;
        String type;           // "Placement", "Result", or "Event"
        String message;        // Notification message content
        String timestamp;      // When the notification was created
        boolean viewed;        // Whether user has read it

        // Constructor to initialize a notification
        Notification(String id, String type, String message, String timestamp, boolean viewed) {
            this.id = id;
            this.type = type;
            this.message = message;
            this.timestamp = timestamp;
            this.viewed = viewed;
        }

        // Check if notification is unread
        boolean isUnread() {
            return !viewed;
        }
    }

    /**
     * Main method - Entry point of the program
     * Orchestrates: API call -> Filtering -> Sorting -> Display
     */
    public static void main(String[] args) {
        try {
            // Step 1: Fetch notifications from the API
            System.out.println("Fetching notifications from API...");
            List<Notification> allNotifications = fetchNotificationsFromAPI();
            
            if (allNotifications.isEmpty()) {
                System.out.println("No notifications found from API.");
                return;
            }
            
            System.out.println("Total notifications fetched: " + allNotifications.size());
            
            // Step 2: Convert list to array for processing
            Notification[] notificationsArray = allNotifications.toArray(new Notification[0]);
            
            // Step 3: Get top 10 unread notifications
            int topCount = 10;
            List<Notification> topNotifications = getTopUnreadNotifications(notificationsArray, topCount);
            
            // Step 4: Display the results
            System.out.println();
            displayNotifications(topNotifications, topCount);
            
        } catch (Exception e) {
            // Handle any unexpected errors
            System.out.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Fetch notifications from the API endpoint
     * 
     * Steps:
     * 1. Create HttpClient
     * 2. Build GET request to API
     * 3. Send request and get response
     * 4. Check if response is successful (200 OK)
     * 5. Parse JSON response manually
     * 6. Convert JSON to Notification objects
     * 
     * @return List of Notification objects from API
     * @throws Exception if API call fails
     */
    static List<Notification> fetchNotificationsFromAPI() throws Exception {
        List<Notification> notifications = new ArrayList<>();
        
        try {
            // Create HTTP client for making requests
            HttpClient client = HttpClient.newHttpClient();
            
            // Build a GET request to the API endpoint
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(API_URL))
                    .GET()
                    .build();
            
            // Send request and receive response
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            // Check if response status is 200 OK
            if (response.statusCode() != 200) {
                throw new Exception("API returned status code: " + response.statusCode());
            }
            
            // Parse JSON response manually (without external library)
            String responseBody = response.body();
            notifications = parseNotificationsFromJSON(responseBody);
            
        } catch (Exception e) {
            // If API fails, show error but don't crash
            System.out.println("Failed to fetch from API: " + e.getMessage());
            System.out.println("Using fallback data...");
            notifications = getFallbackNotifications();
        }
        
        return notifications;
    }

    /**
     * Parse JSON response string into Notification objects
     * Simple JSON parsing without external library
     * 
     * Expected JSON format:
     * {"notifications": [{"ID": "...", "Type": "...", "Message": "...", "Timestamp": "...", "Viewed": true/false}, ...]}
     * 
     * @param jsonString The JSON response string from API
     * @return List of parsed Notification objects
     */
    static List<Notification> parseNotificationsFromJSON(String jsonString) {
        List<Notification> notifications = new ArrayList<>();
        
        try {
            // Extract the notifications array from JSON
            int startIndex = jsonString.indexOf("[");
            int endIndex = jsonString.lastIndexOf("]");
            
            if (startIndex == -1 || endIndex == -1) {
                System.out.println("Invalid JSON format");
                return notifications;
            }
            
            String arrayString = jsonString.substring(startIndex + 1, endIndex);
            
            // Split by objects (simple approach)
            String[] objects = arrayString.split("\\},\\{");
            
            for (String obj : objects) {
                // Clean up brackets
                obj = obj.replace("{", "").replace("}", "");
                
                // Extract fields using simple string parsing
                String id = extractJsonValue(obj, "ID");
                String type = extractJsonValue(obj, "Type");
                String message = extractJsonValue(obj, "Message");
                String timestamp = extractJsonValue(obj, "Timestamp");
                boolean viewed = extractJsonBoolean(obj, "Viewed");
                
                // Create Notification object
                if (!id.isEmpty() && !type.isEmpty()) {
                    Notification notif = new Notification(id, type, message, timestamp, viewed);
                    notifications.add(notif);
                }
            }
            
        } catch (Exception e) {
            System.out.println("Error parsing JSON: " + e.getMessage());
        }
        
        return notifications;
    }

    /**
     * Helper method to extract string value from JSON
     * Looks for key: "value" pattern
     * 
     * @param jsonObject The JSON object string
     * @param key The key to search for
     * @return The value associated with the key
     */
    static String extractJsonValue(String jsonObject, String key) {
        try {
            String searchPattern = "\"" + key + "\":\"";
            int startIndex = jsonObject.indexOf(searchPattern);
            
            if (startIndex == -1) {
                return "";
            }
            
            startIndex += searchPattern.length();
            int endIndex = jsonObject.indexOf("\"", startIndex);
            
            if (endIndex == -1) {
                return "";
            }
            
            return jsonObject.substring(startIndex, endIndex);
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Helper method to extract boolean value from JSON
     * 
     * @param jsonObject The JSON object string
     * @param key The key to search for
     * @return The boolean value
     */
    static boolean extractJsonBoolean(String jsonObject, String key) {
        try {
            String searchPattern = "\"" + key + "\":";
            int startIndex = jsonObject.indexOf(searchPattern);
            
            if (startIndex == -1) {
                return false;
            }
            
            startIndex += searchPattern.length();
            String value = jsonObject.substring(startIndex, Math.min(startIndex + 5, jsonObject.length()));
            
            return value.trim().startsWith("true");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Fallback notifications in case API is unavailable
     * These are used as default data for testing
     * 
     * @return List of sample notifications
     */
    static List<Notification> getFallbackNotifications() {
        List<Notification> notifications = new ArrayList<>();
        
        notifications.add(new Notification("d146095a", "Result", "mid-sem", "2026-04-22 17:51:30", false));
        notifications.add(new Notification("b283218f", "Placement", "CSX Corporation hiring", "2026-04-22 17:51:18", false));
        notifications.add(new Notification("81589ada", "Event", "farewell", "2026-04-22 17:51:06", false));
        notifications.add(new Notification("0005513a", "Result", "mid-sem", "2026-04-22 17:50:54", true));
        notifications.add(new Notification("ea836726", "Result", "project-review", "2026-04-22 17:50:42", false));
        notifications.add(new Notification("003cb427", "Result", "external", "2026-04-22 17:50:30", true));
        notifications.add(new Notification("e5c4ff20", "Result", "project-review", "2026-04-22 17:50:18", false));
        notifications.add(new Notification("1cfce5ee", "Event", "tech-fest", "2026-04-22 17:50:06", false));
        notifications.add(new Notification("cf2885a6", "Result", "project-review", "2026-04-22 17:49:54", false));
        notifications.add(new Notification("8a7412bd", "Placement", "Advanced Micro Devices Inc. hiring", "2026-04-22 17:49:42", true));
        notifications.add(new Notification("a1b2c3d4", "Placement", "New internship opening", "2026-04-22 17:52:10", false));
        notifications.add(new Notification("f1e2d3c4", "Event", "career fair tomorrow", "2026-04-22 17:52:20", false));
        
        return notifications;
    }

    /**
     * Filter unread notifications and return top N sorted by priority
     * 
     * Algorithm:
     * 1. Filter: Keep only notifications where viewed == false
     * 2. Sort: By weight (Placement=3, Result=2, Event=1) in descending order
     * 3. Sort: By timestamp (newer first) if weights are equal
     * 4. Limit: Return only top N notifications
     * 
     * Time Complexity: O(n log n) - due to sorting
     * Space Complexity: O(n) - for storing filtered notifications
     * 
     * Optimization for continuous streams:
     * If new notifications arrive continuously, use PriorityQueue (Min Heap):
     * - Maintain only top 10 notifications
     * - Insert new notification: O(log 10) = O(1)
     * - Much faster than re-sorting entire list each time
     * 
     * @param notifications Array of all notifications
     * @param limit Maximum number to return (usually 10)
     * @return List of top unread notifications sorted by priority
     */
    static List<Notification> getTopUnreadNotifications(Notification[] notifications, int limit) {
        // Step 1: Filter only unread notifications
        List<Notification> unread = new ArrayList<>();
        for (Notification n : notifications) {
            if (n.isUnread()) {
                unread.add(n);
            }
        }
        
        System.out.println("Unread notifications count: " + unread.size());
        
        // Step 2: Sort by priority weight and timestamp
        Collections.sort(unread, new Comparator<Notification>() {
            @Override
            public int compare(Notification notifA, Notification notifB) {
                // Calculate priority weight for both notifications
                int weightA = calculateWeight(notifA.type);
                int weightB = calculateWeight(notifB.type);
                
                // Primary sort: Higher weight comes first
                if (weightA != weightB) {
                    return weightB - weightA;  // Descending: higher weight first
                }
                
                // Secondary sort: Newer timestamp comes first
                return notifB.timestamp.compareTo(notifA.timestamp);  // Descending: newer first
            }
        });
        
        // Step 3: Return only the top N notifications
        if (unread.size() > limit) {
            return unread.subList(0, limit);
        }
        return unread;
    }

    /**
     * Calculate priority weight for a notification type
     * 
     * Priority levels:
     * - Placement: 3 (highest - job opportunities)
     * - Result: 2 (medium - academic/assessment results)
     * - Event: 1 (lowest - general events)
     * 
     * Higher weight = higher priority
     * 
     * @param type The notification type string
     * @return Priority weight (0-3)
     */
    static int calculateWeight(String type) {
        switch (type) {
            case "Placement":
                return 3;
            case "Result":
                return 2;
            case "Event":
                return 1;
            default:
                return 0;
        }
    }

    /**
     * Display notifications in a formatted console output
     * 
     * Format:
     * - Header with notification count
     * - Separator line
     * - Numbered list of notifications
     * - Each shows: type, message, timestamp
     * 
     * @param notifications List of notifications to display
     * @param limit Total limit (for display in header)
     */
    static void displayNotifications(List<Notification> notifications, int limit) {
        System.out.println("Top " + limit + " unread notifications by priority:");
        System.out.println("================================================");
        
        if (notifications.isEmpty()) {
            System.out.println("No unread notifications to display.");
            return;
        }
        
        // Display each notification with number, type, message, and timestamp
        for (int i = 0; i < notifications.size(); i++) {
            Notification n = notifications.get(i);
            System.out.println((i + 1) + ". [" + n.type + "] " + n.message + 
                             "\n   Time: " + n.timestamp);
            System.out.println();
        }
        
        System.out.println("================================================");
        System.out.println("Total unread notifications shown: " + notifications.size());
    }
}
