package com.prototype.to_dolist;
import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    FloatingActionButton btnAdd;

    DBHelper dbHelper;
    ArrayList<Task> taskList;
    TaskAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        btnAdd = findViewById(R.id.btnAdd);
        dbHelper = new DBHelper(this);
        taskList = dbHelper.getAllTasks();
        adapter = new TaskAdapter(this, taskList, dbHelper);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {

            EditText editText = new EditText(this);
            editText.setHint("Enter task");

            new AlertDialog.Builder(this)
                    .setTitle("Add Task")
                    .setView(editText)

                    .setPositiveButton("Save", (dialog, which) -> {

                        String item = editText.getText()
                                .toString()
                                .trim();

                        if (!item.isEmpty()) {

                            dbHelper.addTask(item);
                            taskList.clear();
                            taskList.addAll(dbHelper.getAllTasks());
                            adapter.notifyDataSetChanged();
                        }
                    })

                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }
}