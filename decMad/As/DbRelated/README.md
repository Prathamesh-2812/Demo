# DbRelated — Android Lab Exam Practicals (Q1–Q10)

This Android project contains 10 complete lab exam programs (SQLite CRUD, ListView, Intent, Spinner, SharedPreferences, AlertDialog) organized inside [`MainActivity.java`](app/src/main/java/com/example/dbrelated/MainActivity.java) with a shared [`DBHelper.java`](app/src/main/java/com/example/dbrelated/DBHelper.java).

---

## How to Run Any Particular Program (Q1–Q10)

By default, **Q1 (Student CRUD)** is active in [`MainActivity.java`](app/src/main/java/com/example/dbrelated/MainActivity.java), and **Q2–Q10** are commented out using `/* ... */`.

To run a different question (e.g., **Q5**):
1. Open [`app/src/main/java/com/example/dbrelated/MainActivity.java`](app/src/main/java/com/example/dbrelated/MainActivity.java).
2. Wrap the currently active **Q1** block (its `onCreate` and helper methods) in `/* ... */`.
3. Remove the `/*` and `*/` around the **Q5** block.
4. Click **Run (▶)** in Android Studio.

> **Note:** Keep only **one** question uncommented at a time inside `MainActivity.java`.

---

## All 10 Lab Exam Questions

| # | Program | Layout File | Storage / Key Concepts |
|---|---------|-------------|------------------------|
| **Q1** | Student Record Management (Insert, Update, Delete, Search) | `activity_main.xml` | SQLite (`stud` table), `ContentValues`, `Cursor` |
| **Q2** | Login & Registration System | `activity_q2.xml` | SQLite (`users` table), `rawQuery` login check |
| **Q3** | Employee Database with Salary Filter (`> 25000`) | `activity_q3.xml` | SQLite (`employees` table), `WHERE salary > ?` |
| **Q4** | Library Book Management (Add, Delete, Search by Author) | `activity_q4.xml` | SQLite (`books` table), `LIKE` query |
| **Q5** | To-Do / Notes App (Click to Toggle Done, Long-Click to Delete) | `activity_q5.xml` | SQLite (`todos` table), `ListView`, `ArrayAdapter` |
| **Q6** | Contact Book App (Tap Contact to Open Dialer) | `activity_q6.xml` | SQLite (`contacts` table), `Intent.ACTION_DIAL` |
| **Q7** | Product Inventory & Total Bill Calculator | `activity_q7.xml` | SQLite (`products` table), `Price * Qty` & Grand Total |
| **Q8** | Remember Me & Font Size Settings | `activity_q8.xml` | `SharedPreferences`, `CheckBox` |
| **Q9** | Course Registration & Filter (`CSE`, `IT`, `ENTC`, `MECH`) | `activity_q9.xml` | SQLite (`course_students` table), `Spinner` |
| **Q10** | Delete Confirmation with AlertDialog & View All Students | `activity_q10.xml` | SQLite (`stud` table), `AlertDialog.Builder` |

---

## Database Details (`DBHelper.java`)

- **Database Name:** `StudentDB` (Version `2`)
- **Tables Created in `onCreate`:**
  - `stud (id int primary key, name varchar(50))`
  - `users (id integer primary key autoincrement, username text unique, email text, password text)`
  - `employees (emp_id integer primary key, name text, department text, salary real)`
  - `books (book_id integer primary key, book_name text, author text)`
  - `todos (id integer primary key autoincrement, task text, is_done integer default 0)`
  - `contacts (id integer primary key autoincrement, name text, phone text)`
  - `products (product_id integer primary key, name text, price real, qty integer)`
  - `course_students (roll integer primary key, name text, course text)`

---

## Build Command

```powershell
.\gradlew.bat assembleDebug
```
