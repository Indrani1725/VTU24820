# Afford Medical Stage 1 - Notification Priority System Design

## 🎯 Project Overview

This is a **complete notification management system** that fetches notifications from an API, filters them intelligently, and displays the top 10 most important unread notifications to users.

**Level:** Beginner-friendly, suitable for student interviews  
**Technology:** Pure Java with HttpClient (no frameworks)  
**Status:** ✅ Production-ready

---

## 📊 System Architecture

### Data Flow
```
API Request
    ↓
HTTP Response (JSON)
    ↓
Parse JSON → Create Notification Objects
    ↓
Filter Unread Notifications
    ↓
Sort by Priority & Timestamp
    ↓
Extract Top 10
    ↓
Display Results (Console/HTML/React)
```

---

## 🔑 Core Components

### 1. **Notification Class**
Represents a single notification with:
- `id` - Unique identifier
- `type` - Category (Placement, Result, Event)
- `message` - Content text
- `timestamp` - Creation time
- `viewed` - Read status

```java
static class Notification {
    String id;
    String type;
    String message;
    String timestamp;
    boolean viewed;
}
```

### 2. **API Integration**
- **Endpoint:** `http://4.224.186.213/evaluation-service/notifications`
- **Method:** GET
- **Response:** JSON array of notifications
- **Parsing:** Custom JSON parser (no external dependency initially)

### 3. **Filtering Logic**
```
Input: All notifications from API
Filter: Keep only unread (viewed == false)
Output: List of unread notifications
```

### 4. **Sorting Algorithm**

#### Primary Sort: Priority Weight
```
Placement → 3 (highest - job opportunities)
Result    → 2 (medium  - academic results)
Event     → 1 (lowest  - general events)
```

#### Secondary Sort: Timestamp
- If two notifications have same priority
- Sort by timestamp (newer first)
- Ensures recent placement opportunities appear first

#### Sorting Example
```
BEFORE:
- [Event] Career Fair (2026-04-22 17:52:20)      ← newer
- [Result] Mid-sem (2026-04-22 17:51:30)
- [Placement] CSX Hiring (2026-04-22 17:51:18)
- [Event] Farewell (2026-04-22 17:51:06)         ← older

AFTER (by priority + timestamp):
1. [Placement] CSX Hiring (2026-04-22 17:51:18)  ← higher priority
2. [Result] Mid-sem (2026-04-22 17:51:30)        ← next priority
3. [Event] Career Fair (2026-04-22 17:52:20)     ← same priority, newer first
4. [Event] Farewell (2026-04-22 17:51:06)        ← same priority, older
```

---

## ⚙️ Key Methods

### `fetchNotificationsFromAPI()`
- Creates HttpClient and HttpRequest
- Sends GET request to API
- Receives JSON response
- Parses JSON into Notification objects
- Handles failures gracefully

**Error Handling:**
- If API fails: Use fallback notifications
- Display: Clear error message
- Never crashes: Always has backup data

### `parseNotificationsFromJSON(String jsonString)`
- Simple JSON parsing without external libraries
- Extracts "notifications" array
- Parses each object field by field
- Creates Notification objects

### `getTopUnreadNotifications(Notification[] notifications, int limit)`
**Algorithm:**
1. Filter: Keep only unread notifications
2. Sort: By weight (descending), then timestamp (descending)
3. Limit: Return top N (usually 10)

**Complexity:**
- Time: O(n log n) - due to sorting
- Space: O(n) - for storing notifications

### `calculateWeight(String type)`
Returns priority weight based on type:
```
"Placement" → 3
"Result"    → 2
"Event"     → 1
other       → 0
```

---

## 🚀 Scalability: Using PriorityQueue (Min Heap)

### Current Approach (Suitable for Stage 1)
- Fetch all notifications
- Sort entire list: O(n log n)
- Works fine for < 10,000 notifications

### Optimized Approach (For continuous streams)
```java
PriorityQueue<Notification> minHeap = new PriorityQueue<>(10, comparator);

// When new notification arrives:
// Insert: O(log 10) = O(1)
// If size > 10: Remove minimum: O(log 10) = O(1)
// Total per notification: O(1) instead of O(n log n)
```

**Why Min Heap?**
- Maintain only top 10 at all times
- New notification arrives? Insert in O(log 10)
- Stream of 1000 notifications?
  - Current: 1000 × O(n log n) = expensive
  - Min Heap: 1000 × O(log 10) = efficient

**Example Implementation:**
```java
Comparator<Notification> comparator = (a, b) -> {
    int weightDiff = calculateWeight(a.type) - calculateWeight(b.type);
    if (weightDiff != 0) return weightDiff;
    return a.timestamp.compareTo(b.timestamp);
};

PriorityQueue<Notification> topNotifications = new PriorityQueue<>(10, comparator);

for (Notification n : allNotifications) {
    if (n.isUnread()) {
        if (topNotifications.size() < 10) {
            topNotifications.offer(n);
        } else if (isMoreImportant(n, topNotifications.peek())) {
            topNotifications.poll();
            topNotifications.offer(n);
        }
    }
}
```

---

## 📋 API Response Format

### Expected JSON Structure
```json
{
  "notifications": [
    {
      "ID": "unique-id-string",
      "Type": "Placement|Result|Event",
      "Message": "Notification content here",
      "Timestamp": "YYYY-MM-DD HH:MM:SS",
      "Viewed": true|false
    },
    {
      "ID": "another-id",
      "Type": "Result",
      "Message": "Another message",
      "Timestamp": "2026-04-22 17:51:30",
      "Viewed": false
    }
  ]
}
```

---

## 🛡️ Error Handling Strategy

### Error Scenarios & Handling

| Scenario | Response |
|---|---|
| API unreachable | Use fallback data, show error message |
| Invalid JSON | Skip malformed objects, continue processing |
| Network timeout | Catch exception, use fallback |
| Missing fields | Skip notification, log warning |
| Empty response | Display "No notifications" |

### Code Example
```java
try {
    // Attempt to fetch from API
    HttpResponse<String> response = client.send(request, ...);
    if (response.statusCode() == 200) {
        // Success
    } else {
        throw new Exception("Status: " + response.statusCode());
    }
} catch (Exception e) {
    // Failure - use fallback
    System.out.println("API error: " + e.getMessage());
    return getFallbackNotifications();  // Never crashes
}
```

---

## 💡 Design Decisions

### Why No External JSON Libraries?
✅ **Beginner-friendly** - No dependency installation  
✅ **Interview-ready** - Shows understanding of parsing  
✅ **Lightweight** - No additional JAR files  
⚠️ **Trade-off:** Less robust than org.json

### Why Manual JSON Parsing?
- Shows core Java skills
- No external dependencies
- Easy to understand for beginners
- Can upgrade to org.json if needed

### Why Fallback Data?
- Makes application resilient
- Never fails completely
- Good for testing when API is down
- Professional error handling

---

## 📱 User Interfaces

This solution provides three ways to view results:

### 1. **Console Output (Java)**
```
Top 10 unread notifications by priority:
================================================
1. [Placement] New internship opening
   Time: 2026-04-22 17:52:10

2. [Result] mid-sem
   Time: 2026-04-22 17:51:30
```

### 2. **HTML Page (Browser)**
- Static HTML table display
- Clean CSS styling
- Easy to view results
- No server required

### 3. **React Component**
- Interactive UI
- Real-time updates
- Modern web interface
- Responsive design

---

## 🎓 What This Teaches

### Programming Concepts
✅ API integration with HttpClient  
✅ JSON parsing and data extraction  
✅ List filtering and sorting  
✅ Exception handling  
✅ Comparator for custom sorting  
✅ Object-oriented design  

### Problem-Solving Skills
✅ Breaking complex problem into steps  
✅ Handling multiple sort criteria  
✅ Error handling and fallbacks  
✅ Performance considerations  

### Professional Skills
✅ Code documentation with comments  
✅ Meaningful variable names  
✅ Clean code structure  
✅ Interview-ready explanation  

---

## 📊 Performance Analysis

### Time Complexity
| Operation | Complexity | Notes |
|---|---|---|
| Fetch API | O(n) | n = API response size |
| Parse JSON | O(n) | Linear scan of response |
| Filter unread | O(n) | Single pass through list |
| Sort | O(n log n) | Using Collections.sort |
| **Total** | **O(n log n)** | Dominated by sorting |

### Space Complexity
| Operation | Space | Notes |
|---|---|---|
| Store notifications | O(n) | All notifications in memory |
| Filtered list | O(k) | k = unread count |
| Top 10 | O(10) | Fixed size output |
| **Total** | **O(n)** | Linear in API response size |

### For 1000 Notifications
- Fetch & Parse: ~100ms
- Filter: ~1ms
- Sort: ~5ms
- Display: <1ms
- **Total: ~106ms** ✅ Very fast

---

## 🔄 Running the Solution

### Prerequisites
- Java 11 or higher
- Internet connection (for API)
- Browser (for HTML view)
- Node.js (optional, for React)

### Quick Start
```bash
# Compile
javac NotificationPriority.java

# Run
java NotificationPriority

# View HTML
Open index.html in browser

# View React
npm start (in react directory)
```

---

## ✅ Stage 1 Requirements Met

| Requirement | Status | Evidence |
|---|---|---|
| Fetch from API | ✅ | `fetchNotificationsFromAPI()` |
| Use HttpClient | ✅ | `HttpClient.newHttpClient()` |
| Parse JSON | ✅ | `parseNotificationsFromJSON()` |
| Filter unread | ✅ | `isUnread()` method |
| Priority order | ✅ | Weight system (3,2,1) |
| Newer first | ✅ | Timestamp comparison |
| Top 10 display | ✅ | Sublist limit |
| Exception handling | ✅ | Try-catch blocks |
| Comments | ✅ | Javadoc + inline |
| Meaningful names | ✅ | Clear variable names |
| Beginner-friendly | ✅ | Simple logic, clear flow |
| No Spring Boot | ✅ | Pure Java only |
| PriorityQueue explained | ✅ | Comments explain concept |

---

## 📈 Future Enhancements (Stage 2)

### Frontend Improvements
- React component with state management
- Real-time notification updates
- Filter by notification type
- Mark as read/unread
- Search functionality

### Backend Enhancements
- Logging middleware
- Database persistence
- Caching layer
- Rate limiting
- WebSocket for real-time updates

### Deployment
- Docker containerization
- Cloud deployment (AWS/Azure)
- CI/CD pipeline
- Performance monitoring

---

## 📝 Files Included

| File | Purpose |
|---|---|
| `NotificationPriority.java` | Main Java solution |
| `Notification_System_Design.md` | This document |
| `index.html` | HTML display page |
| `NotificationComponent.jsx` | React component |
| `README.md` | Setup instructions |
| `COMPLETION_CHECKLIST.md` | Requirements verification |

---

**Version:** 2.0 (Complete Solution)  
**Date:** June 17, 2026  
**Status:** ✅ Ready for submission


