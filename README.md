# DSA — NeetCode Solutions

My solutions to data structures and algorithms problems from [NeetCode.io](https://neetcode.io), written in Java.

Submissions are pushed here automatically by NeetCode's GitHub Sync, so the folder layout below follows NeetCode's format. Keep new files in that format so synced and hand-added solutions stay in one place.

---

## Repository structure

```
DSA/
├── Data Structures & Algorithms/      ← NeetCode course / topic folder
│   └── <problem-id>/                  ← one folder per problem (NeetCode's slug)
│       └── submission-N.java          ← each submission NeetCode syncs
├── .gitattributes
├── .gitignore
└── README.md
```

- **Topic folder:** named after the NeetCode course the problem belongs to.
- **Problem folder:** NeetCode's problem slug, e.g. `implement-stack-using-queues`.
- **Files:** NeetCode names synced submissions `submission-N.<ext>`. A file renamed to its class name (e.g. `MyStack.java`) is a solution tidied up to compile and run locally.

---

## Problems

| Problem | Topic | Solution |
|---|---|---|
| [Best Time to Buy and Sell Stock](https://neetcode.io/problems/buy-and-sell-crypto) | Sliding Window | [submission-4.java](Data%20Structures%20%26%20Algorithms/buy-and-sell-crypto/submission-4.java) |
| [Implement Stack Using Queues](https://neetcode.io/problems/implement-stack-using-queues) | Stack / Queue | [MyStack.java](Data%20Structures%20%26%20Algorithms/implement-stack-using-queues/MyStack.java) |

---

## Running solutions locally

The project is set up for IntelliJ IDEA with JDK 21. Open the `Data Structures & Algorithms` folder as the project, then mark a problem folder as a source root (right-click → *Mark Directory as* → *Sources Root*) to compile and run it.

Java requires a `public` class to live in a file with the same name, so rename a synced `submission-N.java` to its class name (as with `MyStack.java`) if you want it to compile.

IntelliJ project files (`.idea/`, `*.iml`) and build output are ignored by Git; see [.gitignore](.gitignore).

---

## NeetCode GitHub Sync

Sync settings live at [neetcode.io/profile/github](https://neetcode.io/profile/github): auto-commit on submission, sync accepted-only or all submissions, and bulk sync of past solutions.
