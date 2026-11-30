package com.example.dbrelated;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {
    public DBHelper(Context c){
        super(c,"StudentDB",null,2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table if not exists stud (id int primary key ,name varchar(50));");
        db.execSQL("create table if not exists users (id integer primary key autoincrement, username text unique, email text, password text);");
        db.execSQL("create table if not exists employees (emp_id integer primary key, name text, department text, salary real);");
        db.execSQL("create table if not exists books (book_id integer primary key, book_name text, author text);");
        db.execSQL("create table if not exists todos (id integer primary key autoincrement, task text, is_done integer default 0);");
        db.execSQL("create table if not exists contacts (id integer primary key autoincrement, name text, phone text);");
        db.execSQL("create table if not exists products (product_id integer primary key, name text, price real, qty integer);");
        db.execSQL("create table if not exists course_students (roll integer primary key, name text, course text);");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        onCreate(db);
    }

    // --- Q1 & Q10: Student CRUD ---
    public boolean insertStudent(int roll, String name){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id", roll);
        values.put("name", name);
        long result = db.insert("stud", null, values);
        return result != -1;
    }

    public boolean updateStudent(int roll, String name){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        int rows = db.update("stud", values, "id = ?", new String[]{String.valueOf(roll)});
        return rows > 0;
    }

    public boolean deleteStudent(int roll){
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete("stud", "id = ?", new String[]{String.valueOf(roll)});
        return rows > 0;
    }

    public String searchStudent(int roll){
        SQLiteDatabase db = this.getReadableDatabase();
        try (Cursor cursor = db.rawQuery("SELECT name FROM stud WHERE id = ?", new String[]{String.valueOf(roll)})) {
            if (cursor.moveToFirst()) {
                return cursor.getString(0);
            }
            return null;
        }
    }

    public List<String> getAllStudents() {
        List<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        try (Cursor c = db.rawQuery("SELECT id, name FROM stud ORDER BY id", null)) {
            while (c.moveToNext()) {
                list.add(c.getInt(0) + " - " + c.getString(1));
            }
        }
        return list;
    }

    // --- Q2: Users (Register & Login) ---
    public boolean registerUser(String username, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("email", email);
        values.put("password", password);
        return db.insert("users", null, values) != -1;
    }

    public boolean checkLogin(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        try (Cursor c = db.rawQuery(
                "SELECT id FROM users WHERE username = ? AND password = ?",
                new String[]{username, password})) {
            return c.moveToFirst();
        }
    }

    // --- Q3: Employees ---
    public boolean insertEmployee(int empId, String name, String dept, double salary) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("emp_id", empId);
        values.put("name", name);
        values.put("department", dept);
        values.put("salary", salary);
        return db.insert("employees", null, values) != -1;
    }

    public List<String> getEmployeesAboveSalary(double minSalary) {
        List<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        try (Cursor c = db.rawQuery(
                "SELECT emp_id, name, department, salary FROM employees WHERE salary > ? ORDER BY salary DESC",
                new String[]{String.valueOf(minSalary)})) {
            while (c.moveToNext()) {
                list.add(c.getInt(0) + " | " + c.getString(1) + " (" + c.getString(2) + ") - Rs." + c.getDouble(3));
            }
        }
        return list;
    }

    // --- Q4: Library Books ---
    public boolean addBook(int bookId, String bookName, String author) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("book_id", bookId);
        values.put("book_name", bookName);
        values.put("author", author);
        return db.insert("books", null, values) != -1;
    }

    public boolean deleteBook(int bookId) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete("books", "book_id = ?", new String[]{String.valueOf(bookId)}) > 0;
    }

    public List<String> searchBooksByAuthor(String author) {
        List<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        try (Cursor c = db.rawQuery(
                "SELECT book_id, book_name, author FROM books WHERE author LIKE ?",
                new String[]{"%" + author + "%"})) {
            while (c.moveToNext()) {
                list.add("[" + c.getInt(0) + "] " + c.getString(1) + " by " + c.getString(2));
            }
        }
        return list;
    }

    // --- Q5: To-Do List ---
    public boolean addTodo(String task) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("task", task);
        values.put("is_done", 0);
        return db.insert("todos", null, values) != -1;
    }

    public void toggleTodo(int id, boolean done) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("is_done", done ? 1 : 0);
        db.update("todos", values, "id = ?", new String[]{String.valueOf(id)});
    }

    public void deleteTodo(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("todos", "id = ?", new String[]{String.valueOf(id)});
    }

    public List<String[]> getAllTodos() {
        List<String[]> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        try (Cursor c = db.rawQuery("SELECT id, task, is_done FROM todos ORDER BY id DESC", null)) {
            while (c.moveToNext()) {
                list.add(new String[]{
                        String.valueOf(c.getInt(0)),
                        c.getString(1),
                        String.valueOf(c.getInt(2))
                });
            }
        }
        return list;
    }

    // --- Q6: Contacts ---
    public boolean addContact(String name, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("phone", phone);
        return db.insert("contacts", null, values) != -1;
    }

    public List<String[]> getAllContacts() {
        List<String[]> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        try (Cursor c = db.rawQuery("SELECT name, phone FROM contacts ORDER BY name", null)) {
            while (c.moveToNext()) {
                list.add(new String[]{c.getString(0), c.getString(1)});
            }
        }
        return list;
    }

    // --- Q7: Products & Bill ---
    public boolean addProduct(int productId, String name, double price, int qty) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("product_id", productId);
        values.put("name", name);
        values.put("price", price);
        values.put("qty", qty);
        return db.insert("products", null, values) != -1;
    }

    public String getBillSummary() {
        SQLiteDatabase db = this.getReadableDatabase();
        StringBuilder sb = new StringBuilder();
        double grandTotal = 0;
        try (Cursor c = db.rawQuery("SELECT product_id, name, price, qty FROM products ORDER BY product_id", null)) {
            while (c.moveToNext()) {
                double lineTotal = c.getDouble(2) * c.getInt(3);
                grandTotal += lineTotal;
                sb.append(c.getInt(0)).append(". ")
                        .append(c.getString(1))
                        .append(" (").append(c.getDouble(2)).append(" x ").append(c.getInt(3)).append(") = ")
                        .append(lineTotal).append("\n");
            }
        }
        if (sb.length() == 0) {
            return "No products added yet.";
        }
        sb.append("\nGrand Total: Rs. ").append(grandTotal);
        return sb.toString();
    }

    // --- Q9: Course Students ---
    public boolean addCourseStudent(int roll, String name, String course) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("roll", roll);
        values.put("name", name);
        values.put("course", course);
        return db.insert("course_students", null, values) != -1;
    }

    public List<String> getStudentsByCourse(String course) {
        List<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        try (Cursor c = db.rawQuery(
                "SELECT roll, name, course FROM course_students WHERE course = ? ORDER BY roll",
                new String[]{course})) {
            while (c.moveToNext()) {
                list.add(c.getInt(0) + " - " + c.getString(1) + " [" + c.getString(2) + "]");
            }
        }
        return list;
    }
}
