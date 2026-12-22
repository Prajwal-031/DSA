# DSA Learning Path for MNC Interviews 🚀

## 📊 Language Choice: Python vs Java (2024 Market Trends)

### **Python - RECOMMENDED for Interviews** ✅

**Advantages:**
- **Faster to write**: Less boilerplate code = more time for problem-solving
- **Readable syntax**: Easier to explain logic to interviewers
- **Industry preference**: 70%+ of tech companies (Google, Meta, Amazon) accept Python
- **Rapid prototyping**: Quick to test ideas during interviews
- **Growing demand**: Python developers are highly sought after

**Best for:**
- FAANG companies (Facebook/Meta, Amazon, Apple, Netflix, Google)
- Startups and tech companies
- Data science and ML roles
- Quick problem-solving in interviews

### **Java - Strong Enterprise Choice** 💼

**Advantages:**
- **Enterprise standard**: Still dominant in large-scale systems
- **Type safety**: Compile-time error checking
- **Performance**: Better for system-level programming
- **Industry presence**: Many MNCs use Java in production

**Best for:**
- Enterprise software companies
- Banking and financial services
- System design roles
- Companies with Java tech stack

### **Recommendation for Interviews:**
**Start with Python** - It's faster to code, easier to debug, and widely accepted. Learn Java as a secondary language for companies that prefer it.

---

## 📚 Learning Path: Basic to Advanced

### **Phase 1: Fundamentals** (Weeks 1-2)
1. ✅ **Arrays** - Current topic
2. **Strings**
3. **Linked Lists**
4. **Stacks & Queues**

### **Phase 2: Intermediate** (Weeks 3-4)
5. **Trees** (Binary Trees, BST)
6. **Graphs** (BFS, DFS)
7. ✅ **Hash Tables** - *COMPLETED* (13 problems, full implementations)
8. **Heaps**

### **Phase 3: Advanced** (Weeks 5-6)
9. **Dynamic Programming**
10. **Greedy Algorithms**
11. **Backtracking**
12. **Trie**
13. **Segment Trees**

### **Phase 4: Algorithms** (Weeks 7-8)
14. **Sorting Algorithms**
15. **Searching Algorithms**
16. **Two Pointers**
17. **Sliding Window**
18. **Bit Manipulation**

---

## 🎯 Interview Strategy

### **Problem-Solving Framework:**
1. **Understand** - Read problem carefully, ask clarifying questions
2. **Examples** - Work through 2-3 examples manually
3. **Approach** - Discuss brute force, then optimize
4. **Code** - Write clean, readable code
5. **Test** - Walk through with examples
6. **Optimize** - Discuss time/space complexity

### **Time Complexity Goals:**
- Easy: O(n) or O(n log n)
- Medium: O(n) or O(n²) with optimization
- Hard: O(n log n) or better

---

## 📁 Repository Structure

```
DSA/
├── README.md (this file)
├── 01_Arrays/
│   ├── README.md (concepts & problems)
│   ├── python/
│   └── java/
├── 02_Strings/
├── 03_Linked_Lists/
├── 04_Stacks_Queues/
├── 05_Trees/
├── 06_Graphs/
├── 07_Heaps/
├── 08_Trie/
├── 09_Dynamic_Programming/
├── 10_Greedy_Algorithms/
├── 11_Backtracking/
├── 12_Segment_Trees/
├── 13_Hash Tables/ ✅ *COMPLETED*
│   ├── README.md (13 LeetCode problems)
│   ├── PRACTICE_PROBLEMS.md (problem tracking)
│   ├── python/hash_tables_basics.py (13 implementations)
│   ├── python/test_01_basics.py (58 unit tests)
│   ├── java/HashTablesBasics.java (13 implementations)
│   └── java/HashTablesBasicsTest.java (43 unit tests)
```

---

## 🚀 Getting Started

1. ✅ **Arrays** - Completed (basic operations & problems)
2. ✅ **Hash Tables** - Completed (13 LeetCode problems with full tests)
3. **Next:** Start with **Strings** → Navigate to `02_Strings/`
4. Practice daily: 2-3 problems minimum
5. Review solutions and optimize
6. Track your progress

---

## 📈 Interview Preparation Tips

- **LeetCode**: Solve 200+ problems
- **Pattern Recognition**: Learn common patterns
- **Mock Interviews**: Practice explaining your approach
- **Time Management**: Easy (15 min), Medium (30 min), Hard (45 min)
- **Communication**: Explain your thought process clearly

---

**Let's start with Arrays!** → Navigate to `01_Arrays/`
**Hash Tables completed!** → Navigate to `13_Hash Tables/`  
**Next: Strings** → Navigate to `02_Strings/`

## Topic automation

Create a numbered topic folder without overwriting an existing topic:

```powershell
.\add_new_topic.ps1 -TopicName "Heaps"
```

The script reports that `14_Heaps` already exists and leaves it untouched. It automatically detects complete profiles under `topic_templates/` by topic name, including `Segment Trees`, `Two Pointer Method`, and `Sliding Window Problems`; those profiles include explanations, links, implementations, tests, and Maven configuration. Rerunning the command fills an untouched scaffold without overwriting existing code. Other topic names receive generic starter scaffolding. Every successful run refreshes the auto-generated Topic Directory below.

Install a daily Windows scheduled task that commits up to 12 changed files spread across numbered topic folders at 9:00 AM:

```powershell
.\daily_commit_scheduler.ps1 -FilesPerDay 12
```

Pushing is opt-in. To enable it on first install:

```powershell
.\daily_commit_scheduler.ps1 -FilesPerDay 12 -PushToGitHub
```

Add `-ReplaceTask` when updating an existing scheduled task. The task ignores changes outside numbered topic folders and stops if the Git index already contains staged changes. To run one batch manually, add `-RunNow`. It does not create commits when there are no changed topic files.

For per-topic automation after edits settle and tests pass, install the logon watcher:

```powershell
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\topic_commit_watcher.ps1 -Install -PushToGitHub
```

The watcher waits for two minutes without edits, runs that topic's PyTest and JUnit suites, then creates one commit per passing topic and pushes it to `origin`. It skips topics without tests or with failing tests, and pauses if the Git index already has staged changes. Remove it with `.\topic_commit_watcher.ps1 -Uninstall`. Its log is under `%LOCALAPPDATA%\DSA-Automation`.

<!-- BEGIN AUTO-GENERATED TOPIC DIRECTORY -->
## Topic Directory

- [01_Arrays](<01_Arrays/README.md>)
- [02_Strings](<02_Strings/README.md>)
- [05_Stack](<05_Stack/README.md>)
- [06_Trie](<06_Trie/README.md>)
- [07_Queue](<07_Queue/README.md>)
- [08_Linklist](<08_Linklist/README.md>)
- [09_Tree](<09_Tree/README.md>)
- [10_Graph](<10_Graph/README.md>)
- [11_Pointer](<11_Pointer/README.md>)
- [13_Hash Tables](<13_Hash Tables/README.md>)
- [14_Heaps](<14_Heaps/README.md>)
- [15_Dynamic Programming](<15_Dynamic Programming/README.md>)
- [16_Greedy Algorithms](<16_Greedy Algorithms/README.md>)
- [17_Bellman-Ford](<17_Bellman-Ford/README.md>)
- [19_TravellingSalesman](<19_TravellingSalesman/README.md>)
- [20_Backtracking](<20_Backtracking/README.md>)
- [21_linear_search](<21_linear_search/README.md>)
- [22_Segment Trees](<22_Segment Trees/README.md>)
- [23_two_pointer_method](<23_two_pointer_method/README.md>)
- [24_sliding_window_problems](<24_sliding_window_problems/README.md>)
- [25_Binary Search](<25_Binary Search/README.md>)
- [26_Bit Manipulation](<26_Bit Manipulation/README.md>)
- [27_2d_array](<27_2d_array/README.md>)
- [28_Hash_table](<28_Hash_table/README.md>)

<!-- END AUTO-GENERATED TOPIC DIRECTORY -->
