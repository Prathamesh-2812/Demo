package com.example.dbrelated;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // =========================================================================
    // Q1: Student Record Management (SQLite CRUD) - CURRENTLY ACTIVE
    // To run another question: comment out Q1 below with /* ... */ and
    // uncomment the question you want to run.
    // =========================================================================
    private DBHelper dbHelper;
    private EditText etRoll;
    private EditText etName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new DBHelper(this);
        etRoll = findViewById(R.id.editTextText);
        etName = findViewById(R.id.editTextText2);

        Button btnInsert = findViewById(R.id.button);
        Button btnUpdate = findViewById(R.id.button2);
        Button btnDelete = findViewById(R.id.button3);
        Button btnSearch = findViewById(R.id.button4);

        btnInsert.setOnClickListener(v -> handleInsert());
        btnUpdate.setOnClickListener(v -> handleUpdate());
        btnDelete.setOnClickListener(v -> handleDelete());
        btnSearch.setOnClickListener(v -> handleSearch());
    }

    private Integer parseRoll() {
        String rollText = etRoll.getText().toString().trim();
        if (rollText.isEmpty()) {
            etRoll.setError("Enter roll number");
            return null;
        }
        try {
            return Integer.parseInt(rollText);
        } catch (NumberFormatException e) {
            etRoll.setError("Invalid roll number");
            return null;
        }
    }

    private String parseName() {
        String nameText = etName.getText().toString().trim();
        if (nameText.isEmpty()) {
            etName.setError("Enter name");
            return null;
        }
        return nameText;
    }

    private void handleInsert() {
        Integer roll = parseRoll();
        String name = parseName();
        if (roll == null || name == null) return;
        boolean inserted = dbHelper.insertStudent(roll, name);
        showToast(inserted ? "Student inserted" : "Insert failed (roll number may already exist)");
    }

    private void handleUpdate() {
        Integer roll = parseRoll();
        String name = parseName();
        if (roll == null || name == null) return;
        boolean updated = dbHelper.updateStudent(roll, name);
        showToast(updated ? "Student updated" : "Student not found");
    }

    private void handleDelete() {
        Integer roll = parseRoll();
        if (roll == null) return;
        boolean deleted = dbHelper.deleteStudent(roll);
        if (deleted) {
            etName.setText("");
            showToast("Student deleted");
        } else {
            showToast("Student not found");
        }
    }

    private void handleSearch() {
        Integer roll = parseRoll();
        if (roll == null) return;
        String name = dbHelper.searchStudent(roll);
        if (name != null) {
            etName.setText(name);
            showToast("Found: " + name);
        } else {
            etName.setText("");
            showToast("Student not found");
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }


    // =========================================================================
    // Q2: Login & Registration System (SQLite)
    // =========================================================================
    /*
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q2);

        DBHelper db = new DBHelper(this);
        EditText etUser = findViewById(R.id.etUsername);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPass = findViewById(R.id.etPassword);
        TextView tvStatus = findViewById(R.id.tvStatus);

        Button btnRegister = findViewById(R.id.btnRegister);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnRegister.setOnClickListener(v -> {
            String u = etUser.getText().toString().trim();
            String e = etEmail.getText().toString().trim();
            String p = etPass.getText().toString().trim();
            if (u.isEmpty() || e.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean ok = db.registerUser(u, e, p);
            tvStatus.setText(ok ? "Registered: " + u : "Registration failed (username exists)");
        });

        btnLogin.setOnClickListener(v -> {
            String u = etUser.getText().toString().trim();
            String p = etPass.getText().toString().trim();
            if (u.isEmpty() || p.isEmpty()) {
                Toast.makeText(this, "Enter username and password", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean valid = db.checkLogin(u, p);
            if (valid) {
                tvStatus.setText("Welcome, " + u + "!");
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
            } else {
                tvStatus.setText("Invalid credentials");
                Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            }
        });
    }
    */


    // =========================================================================
    // Q3: Employee Database with Salary Filter (> 25000)
    // =========================================================================
    /*
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q3);

        DBHelper db = new DBHelper(this);
        EditText etId = findViewById(R.id.etEmpId);
        EditText etName = findViewById(R.id.etEmpName);
        EditText etDept = findViewById(R.id.etEmpDept);
        EditText etSalary = findViewById(R.id.etEmpSalary);
        TextView tvResult = findViewById(R.id.tvEmpResult);

        Button btnAdd = findViewById(R.id.btnAddEmp);
        Button btnFilter = findViewById(R.id.btnFilterSalary);

        btnAdd.setOnClickListener(v -> {
            String idStr = etId.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String dept = etDept.getText().toString().trim();
            String salStr = etSalary.getText().toString().trim();
            if (idStr.isEmpty() || name.isEmpty() || dept.isEmpty() || salStr.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean ok = db.insertEmployee(
                    Integer.parseInt(idStr),
                    name,
                    dept,
                    Double.parseDouble(salStr)
            );
            Toast.makeText(this, ok ? "Employee added" : "Insert failed", Toast.LENGTH_SHORT).show();
        });

        btnFilter.setOnClickListener(v -> {
            List<String> list = db.getEmployeesAboveSalary(25000);
            tvResult.setText(list.isEmpty() ? "No employees with salary > 25000" : String.join("\n", list));
        });
    }
    */


    // =========================================================================
    // Q4: Book / Library Management App
    // =========================================================================
    /*
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q4);

        DBHelper db = new DBHelper(this);
        EditText etBookId = findViewById(R.id.etBookId);
        EditText etBookName = findViewById(R.id.etBookName);
        EditText etAuthor = findViewById(R.id.etAuthor);
        TextView tvResult = findViewById(R.id.tvBookResult);

        Button btnAdd = findViewById(R.id.btnAddBook);
        Button btnDelete = findViewById(R.id.btnDeleteBook);
        Button btnSearch = findViewById(R.id.btnSearchAuthor);

        btnAdd.setOnClickListener(v -> {
            String idStr = etBookId.getText().toString().trim();
            String bName = etBookName.getText().toString().trim();
            String author = etAuthor.getText().toString().trim();
            if (idStr.isEmpty() || bName.isEmpty() || author.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean ok = db.addBook(Integer.parseInt(idStr), bName, author);
            Toast.makeText(this, ok ? "Book added" : "Add failed", Toast.LENGTH_SHORT).show();
        });

        btnDelete.setOnClickListener(v -> {
            String idStr = etBookId.getText().toString().trim();
            if (idStr.isEmpty()) {
                Toast.makeText(this, "Enter Book ID", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean ok = db.deleteBook(Integer.parseInt(idStr));
            Toast.makeText(this, ok ? "Book deleted" : "Book not found", Toast.LENGTH_SHORT).show();
        });

        btnSearch.setOnClickListener(v -> {
            String author = etAuthor.getText().toString().trim();
            List<String> books = db.searchBooksByAuthor(author);
            tvResult.setText(books.isEmpty() ? "No books found" : String.join("\n", books));
        });
    }
    */


    // =========================================================================
    // Q5: To-Do / Notes App (SQLite + ListView)
    // =========================================================================
    /*
    private DBHelper db;
    private List<String[]> todos;
    private ArrayAdapter<String> adapter;
    private List<String> displayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q5);

        db = new DBHelper(this);
        EditText etTodo = findViewById(R.id.etTodo);
        Button btnAdd = findViewById(R.id.btnAddTodo);
        ListView lvTodos = findViewById(R.id.lvTodos);

        displayList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, displayList);
        lvTodos.setAdapter(adapter);
        refreshTodoList();

        btnAdd.setOnClickListener(v -> {
            String task = etTodo.getText().toString().trim();
            if (task.isEmpty()) {
                Toast.makeText(this, "Enter a task", Toast.LENGTH_SHORT).show();
                return;
            }
            db.addTodo(task);
            etTodo.setText("");
            refreshTodoList();
        });

        lvTodos.setOnItemClickListener((parent, view, position, id) -> {
            String[] item = todos.get(position);
            db.toggleTodo(Integer.parseInt(item[0]), !"1".equals(item[2]));
            refreshTodoList();
        });

        lvTodos.setOnItemLongClickListener((parent, view, position, id) -> {
            db.deleteTodo(Integer.parseInt(todos.get(position)[0]));
            Toast.makeText(this, "Task deleted", Toast.LENGTH_SHORT).show();
            refreshTodoList();
            return true;
        });
    }

    private void refreshTodoList() {
        todos = db.getAllTodos();
        displayList.clear();
        for (String[] t : todos) {
            displayList.add(("1".equals(t[2]) ? "[Done] " : "[ ] ") + t[1]);
        }
        adapter.notifyDataSetChanged();
    }
    */


    // =========================================================================
    // Q6: Contact Book App (SQLite + ACTION_DIAL Intent)
    // =========================================================================
    /*
    private DBHelper db;
    private List<String[]> contacts;
    private List<String> displayList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q6);

        db = new DBHelper(this);
        EditText etName = findViewById(R.id.etContactName);
        EditText etPhone = findViewById(R.id.etContactPhone);
        Button btnSave = findViewById(R.id.btnSaveContact);
        ListView lvContacts = findViewById(R.id.lvContacts);

        displayList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, displayList);
        lvContacts.setAdapter(adapter);
        refreshContacts();

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Enter name and phone", Toast.LENGTH_SHORT).show();
                return;
            }
            db.addContact(name, phone);
            etName.setText("");
            etPhone.setText("");
            refreshContacts();
        });

        lvContacts.setOnItemClickListener((parent, view, position, id) -> {
            String phone = contacts.get(position)[1];
            startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + phone)));
        });
    }

    private void refreshContacts() {
        contacts = db.getAllContacts();
        displayList.clear();
        for (String[] c : contacts) {
            displayList.add(c[0] + " - " + c[1]);
        }
        adapter.notifyDataSetChanged();
    }
    */


    // =========================================================================
    // Q7: Product / Inventory Management with Total Bill
    // =========================================================================
    /*
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q7);

        DBHelper db = new DBHelper(this);
        EditText etId = findViewById(R.id.etProdId);
        EditText etName = findViewById(R.id.etProdName);
        EditText etPrice = findViewById(R.id.etProdPrice);
        EditText etQty = findViewById(R.id.etProdQty);
        TextView tvBill = findViewById(R.id.tvBillResult);

        Button btnAdd = findViewById(R.id.btnAddProduct);
        Button btnBill = findViewById(R.id.btnShowBill);

        btnAdd.setOnClickListener(v -> {
            String idStr = etId.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();
            String qtyStr = etQty.getText().toString().trim();
            if (idStr.isEmpty() || name.isEmpty() || priceStr.isEmpty() || qtyStr.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean ok = db.addProduct(
                    Integer.parseInt(idStr),
                    name,
                    Double.parseDouble(priceStr),
                    Integer.parseInt(qtyStr)
            );
            Toast.makeText(this, ok ? "Product added" : "Insert failed", Toast.LENGTH_SHORT).show();
        });

        btnBill.setOnClickListener(v -> tvBill.setText(db.getBillSummary()));
    }
    */


    // =========================================================================
    // Q8: SharedPreferences (Remember Me & Font Size)
    // =========================================================================
    /*
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q8);

        EditText etUser = findViewById(R.id.etPrefUsername);
        EditText etPass = findViewById(R.id.etPrefPassword);
        CheckBox cbRemember = findViewById(R.id.cbRememberMe);
        CheckBox cbLarge = findViewById(R.id.cbLargeText);
        Button btnSave = findViewById(R.id.btnSavePrefs);
        TextView tvStatus = findViewById(R.id.tvPrefStatus);

        SharedPreferences prefs = getSharedPreferences("UserSettings", MODE_PRIVATE);
        boolean remember = prefs.getBoolean("remember", false);
        boolean largeText = prefs.getBoolean("largeText", false);
        cbRemember.setChecked(remember);
        cbLarge.setChecked(largeText);

        if (remember) {
            String savedUser = prefs.getString("username", "");
            etUser.setText(savedUser);
            tvStatus.setText("Welcome back, " + savedUser + "!");
        }
        tvStatus.setTextSize(largeText ? 24f : 16f);

        btnSave.setOnClickListener(v -> {
            String user = etUser.getText().toString().trim();
            boolean rem = cbRemember.isChecked();
            boolean large = cbLarge.isChecked();

            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean("remember", rem);
            editor.putBoolean("largeText", large);
            editor.putString("username", rem ? user : "");
            editor.apply();

            tvStatus.setTextSize(large ? 24f : 16f);
            tvStatus.setText(rem ? "Saved for " + user : "Settings saved (not remembered)");
            Toast.makeText(this, "Preferences saved", Toast.LENGTH_SHORT).show();
        });
    }
    */


    // =========================================================================
    // Q9: Spinner + SQLite Course Registration & Filter
    // =========================================================================
    /*
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q9);

        DBHelper db = new DBHelper(this);
        EditText etRoll = findViewById(R.id.etCourseRoll);
        EditText etName = findViewById(R.id.etCourseName);
        Spinner spCourse = findViewById(R.id.spCourse);
        Button btnReg = findViewById(R.id.btnRegisterCourse);
        Button btnFilter = findViewById(R.id.btnFilterCourse);
        TextView tvResult = findViewById(R.id.tvCourseResult);

        String[] courses = {"CSE", "IT", "ENTC", "MECH"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, courses);
        spCourse.setAdapter(adapter);

        btnReg.setOnClickListener(v -> {
            String rStr = etRoll.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String course = spCourse.getSelectedItem().toString();
            if (rStr.isEmpty() || name.isEmpty()) {
                Toast.makeText(this, "Enter roll and name", Toast.LENGTH_SHORT).show();
                return;
            }
            boolean ok = db.addCourseStudent(Integer.parseInt(rStr), name, course);
            Toast.makeText(this, ok ? "Registered in " + course : "Registration failed", Toast.LENGTH_SHORT).show();
        });

        btnFilter.setOnClickListener(v -> {
            String course = spCourse.getSelectedItem().toString();
            List<String> list = db.getStudentsByCourse(course);
            tvResult.setText(list.isEmpty() ? "No students in " + course : String.join("\n", list));
        });
    }
    */


    // =========================================================================
    // Q10: AlertDialog Delete Confirmation (SQLite)
    // =========================================================================
    /*
    private DBHelper db;
    private TextView tvList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_q10);

        db = new DBHelper(this);
        EditText etRoll = findViewById(R.id.etDelRoll);
        Button btnDelete = findViewById(R.id.btnAlertDelete);
        Button btnView = findViewById(R.id.btnViewStudents);
        tvList = findViewById(R.id.tvStudentList);

        refreshStudentList();

        btnView.setOnClickListener(v -> refreshStudentList());

        btnDelete.setOnClickListener(v -> {
            String rStr = etRoll.getText().toString().trim();
            if (rStr.isEmpty()) {
                Toast.makeText(this, "Enter Roll Number", Toast.LENGTH_SHORT).show();
                return;
            }
            int roll = Integer.parseInt(rStr);
            new AlertDialog.Builder(this)
                    .setTitle("Confirm Delete")
                    .setMessage("Are you sure you want to delete Roll No " + roll + "?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        boolean deleted = db.deleteStudent(roll);
                        Toast.makeText(this, deleted ? "Deleted" : "Not found", Toast.LENGTH_SHORT).show();
                        refreshStudentList();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    private void refreshStudentList() {
        List<String> students = db.getAllStudents();
        tvList.setText(students.isEmpty() ? "No students in database." : String.join("\n", students));
    }
    */
}
