package com.example.assign3;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class DocumentManagementActivity extends AppCompatActivity {

    private LinearLayout docItemCard;
    private TextView tvDocTitle;
    private TextView tvDocSubtitle;
    private TextView tvDocLastAction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_document_management);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Document Management");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        docItemCard = findViewById(R.id.docItemCard);
        tvDocTitle = findViewById(R.id.tvDocTitle);
        tvDocSubtitle = findViewById(R.id.tvDocSubtitle);
        tvDocLastAction = findViewById(R.id.tvDocLastAction);

        // Register document card for Context Menu
        registerForContextMenu(docItemCard);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Document Operations");
        getMenuInflater().inflate(R.menu.menu_pract16, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        String opName = item.getTitle().toString();

        if (id == R.id.ctx_doc_open) {
            tvDocSubtitle.setText("Status: Document Opened in Viewer");
            showOperation("Open: Opening Android_Assignment_Report.pdf...");
            return true;
        } else if (id == R.id.ctx_doc_edit) {
            tvDocSubtitle.setText("Status: Document in Edit Mode");
            showOperation("Edit: Edit mode activated for document.");
            return true;
        } else if (id == R.id.ctx_doc_copy) {
            showOperation("Copy: Document copied to clipboard/folder.");
            return true;
        } else if (id == R.id.ctx_doc_delete) {
            tvDocSubtitle.setText("Status: Marked for Deletion");
            showOperation("Delete: Document deleted from directory.");
            return true;
        }
        return super.onContextItemSelected(item);
    }

    private void showOperation(String msg) {
        tvDocLastAction.setText("Selected Operation: " + msg);
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
