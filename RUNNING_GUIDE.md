# Complete Afford Medical Stage 1 Solution - Running Guide

## 📋 Quick Overview

This solution has **three different ways to view the results**:

1. **Java Console Application** - Terminal output
2. **HTML Web Page** - Browser display (static)
3. **React Component** - Interactive React application

Choose based on your needs or run all three!

---

## ✅ Option 1: Java Console Application

### Prerequisites
- Java 11 or higher installed
- Terminal/Command Prompt

### Steps to Run

**Step 1: Navigate to project folder**
```bash
cd C:\AffordMed_Stage1
```

**Step 2: Compile the Java code**
```bash
javac NotificationPriority.java
```

**Step 3: Run the application**
```bash
java NotificationPriority
```

### Expected Output
```
Fetching notifications from API...
Total notifications fetched: 12
Unread notifications count: 9

Top 10 unread notifications by priority:
================================================
1. [Placement] New internship opening
   Time: 2026-04-22 17:52:10

2. [Placement] CSX Corporation hiring
   Time: 2026-04-22 17:51:18

3. [Result] mid-sem
   Time: 2026-04-22 17:51:30
...
================================================
Total unread notifications shown: 9
```

### What's Happening
✅ Fetches from API endpoint  
✅ Parses JSON response  
✅ Filters unread notifications  
✅ Sorts by priority and timestamp  
✅ Displays top 10  
✅ Handles errors gracefully  

---

## ✅ Option 2: HTML Web Page

### Prerequisites
- Any modern web browser (Chrome, Firefox, Edge, Safari)
- No server required

### Steps to Run

**Step 1: Navigate to project folder**
```bash
cd C:\AffordMed_Stage1
```

**Step 2: Open the HTML file in browser**

#### Method A: Double-click the file
- Find `index.html` in the folder
- Double-click it
- Browser will open automatically

#### Method B: Right-click and open with browser
- Right-click `index.html`
- Select "Open with" → Choose your browser

#### Method C: Command line
```bash
# On Windows
start index.html

# On macOS
open index.html

# On Linux
xdg-open index.html
```

### What You'll See
```
┌─────────────────────────────────────────┐
│  📬 Notification Priority System        │
│  Afford Medical - Stage 1 Solution      │
├─────────────────────────────────────────┤
│ Total: 9  │  Placement: 2  │  Result: 4 │
├─────────────────────────────────────────┤
│ #  │ Type      │ Message         │ Time │
├─────────────────────────────────────────┤
│ 1. │ Placement │ New internship  │ ...  │
│ 2. │ Placement │ CSX Hiring      │ ...  │
│ 3. │ Result    │ mid-sem         │ ...  │
...
└─────────────────────────────────────────┘
```

### Features
✅ Clean, professional design  
✅ Color-coded notification types  
✅ Statistics cards (total, by type)  
✅ Responsive (works on mobile)  
✅ Priority legend  
✅ Real-time timestamp  

---

## ✅ Option 3: React Component

### Prerequisites
- Node.js 14+ and npm installed
- Basic React knowledge
- A React project already created

### Setup Steps

**Step 1: Copy files to your React project**
```bash
# Copy component files to src folder
cp NotificationComponent.jsx src/
cp NotificationComponent.css src/
```

**Step 2: Import in your App.js**
```jsx
import NotificationComponent from './NotificationComponent';

function App() {
  return (
    <div className="App">
      <NotificationComponent />
    </div>
  );
}

export default App;
```

**Step 3: Run React development server**
```bash
npm start
```

### Expected Result
- Browser opens at `http://localhost:3000`
- Interactive notification display
- Can filter by type
- Can mark notifications as read

### React Component Features
✅ Interactive filtering (All/Placement/Result/Event)  
✅ Mark as read functionality  
✅ Real-time statistics  
✅ Smooth animations  
✅ Responsive mobile design  
✅ Loading and error states  
✅ Clean React best practices  

### Component Props (Optional Enhancement)
```jsx
// You can pass data as props
<NotificationComponent 
  notifications={notificationsArray}
  onMarkRead={(id) => handleMarkRead(id)}
  maxDisplay={10}
/>
```

---

## 🔍 Troubleshooting

### Java Issues

**"javac: command not found"**
- Solution: Install Java JDK (not just JRE)
- Verify: `java -version`

**"Connection refused" when running Java**
- Solution: API might be temporarily down
- Fallback: Program uses sample data
- Output: Will still display correctly

**"Port already in use" error**
- Solution: Close other Java applications

---

### HTML Issues

**"File not found" when opening HTML**
- Solution: Make sure `index.html` is in the folder
- Check file exists: `dir index.html` (Windows) or `ls index.html` (Mac/Linux)

**Blank page in browser**
- Solution: Check browser console (F12 key)
- Clear cache: Ctrl+Shift+Delete

**Styles look broken**
- Solution: JavaScript might be disabled
- Enable JavaScript in browser settings

---

### React Issues

**"npm: command not found"**
- Solution: Install Node.js from nodejs.org
- Verify: `npm -v`

**"Module not found: NotificationComponent"**
- Solution: Make sure files are in correct folder
- Check path in import statement

**Port 3000 already in use**
```bash
# Find process using port 3000
# Windows
netstat -ano | findstr :3000

# Mac/Linux
lsof -i :3000

# Kill process
kill -9 <PID>
```

---

## 📊 Comparison: Which Option to Use?

| Feature | Java | HTML | React |
|---------|------|------|-------|
| Setup difficulty | Easy | Very Easy | Medium |
| Interactivity | None | Limited | High |
| Mobile friendly | N/A | Yes | Yes |
| Filtering | No | No | Yes ✨ |
| Mark as read | No | No | Yes ✨ |
| Real-time updates | No | No | Yes ✨ |
| Browser required | No | Yes | Yes |
| Interview-ready | Yes ✨ | Yes | Yes ✨ |
| Best for demonstrations | Yes | Yes | Yes ✨ |

**Recommendation:**
- **Java**: Best for understanding the algorithm
- **HTML**: Best for quick viewing
- **React**: Best for production and interviews

---

## 🚀 Complete Setup (All Three)

Want to run all three at once?

### Windows PowerShell
```powershell
# Terminal 1: Java
cd C:\AffordMed_Stage1
javac NotificationPriority.java
java NotificationPriority

# Terminal 2: HTML
start index.html

# Terminal 3: React (if you have a React project)
cd path/to/your/react-app
npm start
```

### macOS/Linux
```bash
# Terminal 1: Java
cd ~/AffordMed_Stage1
javac NotificationPriority.java
java NotificationPriority &

# Terminal 2: HTML
open index.html &

# Terminal 3: React
cd ~/path/to/react-app
npm start
```

---

## 🎯 Testing the Solution

### Test Case 1: Verify Sorting
Check output shows:
- ✅ All Placement notifications first
- ✅ Then Result notifications
- ✅ Then Event notifications
- ✅ Within same type, newer timestamps first

### Test Case 2: Verify Filtering
Check that only unread notifications are shown:
- ✅ No notification shows `viewed: true`
- ✅ All shown have `viewed: false`

### Test Case 3: Verify Top 10
- ✅ Never shows more than 10
- ✅ Shows up to 10 if available

### Test Case 4: API Fallback
To test API fallback:
1. Disconnect internet (or block API)
2. Run Java application
3. Should still show fallback data
4. Should display error message

---

## 📝 Code Quality Checklist

Before submission, verify:

✅ Java code compiles without errors  
✅ Java program runs and shows output  
✅ HTML page opens in browser  
✅ HTML displays notifications correctly  
✅ React component (if included) works  
✅ All comments explain logic  
✅ Variable names are meaningful  
✅ Error handling is present  

---

## 🎓 Learning Outcomes

After completing this solution, you've learned:

### Java Concepts
✅ HttpClient for API calls  
✅ JSON parsing (manual approach)  
✅ Collections (List, ArrayList)  
✅ Comparator for custom sorting  
✅ Exception handling  
✅ Javadoc comments  

### Web Technologies
✅ HTML semantic markup  
✅ CSS styling and layout  
✅ JavaScript DOM manipulation  
✅ React components and hooks  
✅ Responsive design  

### Problem-Solving
✅ Algorithm design  
✅ Data structure selection  
✅ Error handling  
✅ Performance optimization  
✅ User interface design  

---

## 📞 Support

If something doesn't work:

1. **Check Java is installed**: `java -version`
2. **Check file exists**: `ls -la` or `dir`
3. **Read error message carefully** - it usually tells you the solution
4. **Try simpler option first** (HTML before React)
5. **Clear browser cache** (Ctrl+Shift+Delete)
6. **Restart terminal/browser**

---

## 🎉 You're Ready!

Choose your preferred option and run the solution. All three will show the same results - just in different formats.

**Recommended for demonstration:**
1. Run Java first (shows understanding of algorithm)
2. Show HTML page (visual presentation)
3. Show React (if available - shows modern skills)

Good luck! 🚀

