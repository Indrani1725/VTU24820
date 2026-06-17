# Setup Guide - NotificationPriority

## Prerequisites

This project requires:
- Java 11 or higher (for HttpClient)
- The `org.json` library for JSON parsing

## Installation Steps

### Step 1: Download org.json Library

Download `json-20231013.jar` from [mvnrepository.com/artifact/org.json/json](https://mvnrepository.com/artifact/org.json/json) or use a package manager.

### Step 2: Compile the Code

#### Option A: With the library in the same directory
```bash
javac -cp ".:json-20231013.jar" NotificationPriority.java
```

#### Option B: With the library in a subdirectory
```bash
mkdir lib
# Place json-20231013.jar in the lib directory
javac -cp ".:lib/*" NotificationPriority.java
```

### Step 3: Run the Program

#### Option A:
```bash
java -cp ".:json-20231013.jar" NotificationPriority
```

#### Option B:
```bash
java -cp ".:lib/*" NotificationPriority
```

## What the Program Does

1. **Fetches notifications** from the API at `http://4.224.186.213/evaluation-service/notifications`
2. **Filters unread** notifications only
3. **Sorts by priority**: Placement (highest) → Result (medium) → Event (lowest)
4. **Sorts by timestamp**: Newer notifications appear first within the same priority
5. **Displays top 10** unread notifications with formatting

## Expected Output

```
Top 10 unread notifications by priority:
------------------------------------------------
1. [Placement] New internship opening (2026-04-22 17:52:10)
2. [Placement] CSX Corporation hiring (2026-04-22 17:51:18)
3. [Result] mid-sem (2026-04-22 17:51:30)
...
Total unread notifications shown: 10
```

## Troubleshooting

### "ClassNotFoundException: org.json.JSONObject"
- Ensure the JSON library JAR is in your classpath when compiling and running

### "Connection refused" or API error
- Check if the API URL is accessible: `http://4.224.186.213/evaluation-service/notifications`
- Ensure you have internet connectivity

### Java version error
- Confirm you have Java 11+: `java -version`

## Key Improvements Made

✅ Fetches real notifications from API  
✅ Proper exception handling with try-catch  
✅ Detailed comments explaining every step  
✅ Separate methods for cleaner code  
✅ Weight calculation method for priority  
✅ PriorityQueue concept mentioned in comments  
✅ Beginner-friendly and interview-ready  
✅ No Spring Boot or heavy frameworks  
