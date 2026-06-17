# AffordMed Notification Priority System - Stage 1

## 📌 Project Overview

This is a **Stage 1 submission** for the AffordMed Notification Priority System. The application fetches notifications from an API, filters unread ones, and displays the top 10 notifications sorted by priority and timestamp.

**Level:** Beginner-friendly Java solution suitable for interviews and coursework  
**Framework:** Pure Java with HttpClient and org.json  
**Main Requirement:** Display top 10 unread notifications by priority

---

## 🎯 What This Solution Does

1. **Fetches notifications** from the API endpoint
2. **Filters unread** notifications only
3. **Ranks by priority:**
   - Placement (highest - weight 3)
   - Result (medium - weight 2)
   - Event (lowest - weight 1)
4. **Sorts by timestamp:** Newer notifications first within same priority
5. **Displays top 10** in formatted output

---

## 📦 Files Included

```
AffordMed_Stage1/
├── NotificationPriority.java          # Main Java solution with API integration
├── Notification_System_Design.md      # Architecture and algorithm explanation
├── SETUP_GUIDE.md                     # Installation and setup instructions
├── COMPLETION_CHECKLIST.md            # What's done and what's missing
├── setup.bat                          # Helper script for setup
└── README.md                          # This file
```

---

## 🚀 Quick Start

### Step 1: Download Required Library

The project uses `org.json` for JSON parsing.

**Option A: Automatic (Windows)**
```bash
setup.bat
```
Then manually download `json-20231013.jar` and place it in the `lib` folder.

**Option B: Manual Download**
1. Go to [mvnrepository.com/artifact/org.json/json](https://mvnrepository.com/artifact/org.json/json)
2. Download the latest JAR file (e.g., `json-20231013.jar`)
3. Create a `lib` folder in the project directory
4. Place the JAR file in the `lib` folder

### Step 2: Compile

```bash
javac -cp ".:lib/*" NotificationPriority.java
```

### Step 3: Run

```bash
java -cp ".:lib/*" NotificationPriority
```

---

## 📊 Expected Output

```
Top 10 unread notifications by priority:
------------------------------------------------
1. [Placement] New internship opening (2026-04-22 17:52:10)
2. [Placement] CSX Corporation hiring (2026-04-22 17:51:18)
3. [Result] mid-sem (2026-04-22 17:51:30)
4. [Result] project-review (2026-04-22 17:50:42)
5. [Result] project-review (2026-04-22 17:50:18)
6. [Result] project-review (2026-04-22 17:49:54)
7. [Event] career fair tomorrow (2026-04-22 17:52:20)
8. [Event] farewell (2026-04-22 17:51:06)
9. [Event] tech-fest (2026-04-22 17:50:06)
Total unread notifications shown: 9
```

---

## 💻 Code Structure

### Notification Class
```java
static class Notification {
    String id;
    String type;           // "Placement", "Result", or "Event"
    String message;        // Notification message
    String timestamp;      // When it was created
    boolean viewed;        // Whether user has read it
    
    boolean isUnread() { return !viewed; }
}
```

### Main Methods

| Method | Purpose |
|--------|---------|
| `main()` | Entry point - coordinates the entire flow |
| `fetchNotificationsFromAPI()` | Calls API and parses JSON response |
| `getTopUnreadNotifications()` | Filters and sorts notifications |
| `calculateWeight()` | Returns priority weight for a type |
| `displayNotifications()` | Prints formatted output |

---

## 🔑 Key Features

✅ **API Integration** - Uses Java HttpClient for modern HTTP requests  
✅ **JSON Parsing** - Parses API response using org.json library  
✅ **Exception Handling** - Try-catch blocks with meaningful error messages  
✅ **Priority Algorithm** - Weight-based sorting with timestamp tiebreaker  
✅ **Well-Commented Code** - Every step explained for beginners  
✅ **Interview-Ready** - Clean code suitable for technical interviews  
✅ **Beginner-Friendly** - No advanced frameworks or complex patterns  

---

## 🧠 Algorithm Explanation

### Sorting Logic
1. **Primary Sort:** By notification type weight (descending)
   - Placement (weight 3) comes before Result (weight 2)
   - Result comes before Event (weight 1)

2. **Secondary Sort:** By timestamp (descending)
   - Newer notifications appear first
   - Used when two notifications have the same priority

3. **Filtering:** Only unread notifications are considered
   - Viewed notifications are excluded from the display

### Time Complexity
- **Fetching:** O(n) where n = total notifications from API
- **Filtering:** O(n)
- **Sorting:** O(n log n) using built-in Collections.sort()
- **Limiting:** O(10) to extract top 10
- **Overall:** O(n log n)

### Space Complexity
- O(n) to store all notifications from API

### Future Optimization
For continuous notification streams, use a **Min Heap (PriorityQueue)**:
- Maintain only top 10 at any time
- Insertion: O(log 10) = O(1)
- Much faster when handling thousands of new notifications

---

## ⚠️ Error Handling

The solution includes proper error handling for:

| Error | Handling |
|-------|----------|
| API connection fails | Displays "Failed to fetch notifications from API" message |
| Invalid JSON response | Exception caught and printed |
| Non-200 status code | Displays status code in error message |
| Missing JSON fields | JSONException caught with error details |

---

## 📋 Stage 1 Compliance

This solution meets all Stage 1 requirements:

- ✅ Fetches notifications from the provided API
- ✅ Filters unread notifications
- ✅ Sorts by priority and timestamp
- ✅ Displays top 10 notifications
- ✅ Uses simple, beginner-friendly code
- ✅ No databases or complex frameworks
- ✅ Includes proper exception handling
- ✅ Well-documented with comments
- ✅ Suitable for interview/assessment submission
- ✅ No hardcoded data (API-driven)

---

## 📚 API Reference

### Endpoint
```
GET http://4.224.186.213/evaluation-service/notifications
```

### Response Format
```json
{
  "notifications": [
    {
      "ID": "unique-id",
      "Type": "Placement|Result|Event",
      "Message": "Notification message",
      "Timestamp": "YYYY-MM-DD HH:MM:SS",
      "Viewed": true|false
    },
    ...
  ]
}
```

---

## 🔧 Troubleshooting

### "ClassNotFoundException: org.json.JSONObject"
**Solution:** Ensure the JSON JAR is in the classpath during both compilation and execution

### "Connection refused" or timeout
**Solution:** Check if the API is accessible - try opening the URL in a browser

### Java version error
**Solution:** Confirm Java 11+: `java -version`

See `SETUP_GUIDE.md` for more troubleshooting steps.

---

## 📝 For Assessment/Interview

### What to Submit
1. `NotificationPriority.java` - Source code
2. `Notification_System_Design.md` - Design document
3. Output screenshots or logs showing the program running
4. This README for context

### How to Discuss in Interview
- Explain the filtering logic (unread only)
- Discuss the priority weight system
- Talk about sorting algorithm and complexity
- Mention how you'd optimize with PriorityQueue for scalability
- Explain exception handling approach
- Discuss API integration and JSON parsing

---

## 🚀 Next Steps

### For Stage 2
Build a React frontend that:
- Displays all notifications on one page
- Displays priority notifications on another page
- Marks notifications as read/unread
- Uses Material UI for styling
- Integrates logging middleware

### For Production
- Add database persistence
- Implement caching strategy
- Add comprehensive logging
- Add rate limiting
- Implement WebSocket for real-time updates

---

## 📞 Questions?

Refer to:
- `SETUP_GUIDE.md` - For setup issues
- `Notification_System_Design.md` - For algorithm details
- `COMPLETION_CHECKLIST.md` - For project status

---

## 📅 Last Updated
June 17, 2026

**Version:** 1.1 (Improved with API Integration)  
**Status:** ✅ Complete for Stage 1

