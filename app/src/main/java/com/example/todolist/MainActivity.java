package com.example.todolist;

import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private EditText etTask;
    private RecyclerView rvTasks;
    private MyAdapter adapter;
    private List<String> taskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTask = findViewById(R.id.etTask);
        rvTasks = findViewById(R.id.rvTasks);
        Button btnAdd = findViewById(R.id.btnAdd);
        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);

        // Load saved tasks
        taskList = TaskStorage.loadTasks(this);

        // Set up adapter with delete callback
        adapter = new MyAdapter(taskList, task -> {
            taskList.remove(task);
            saveAndRefresh();
            Toast.makeText(MainActivity.this, "Deleted: " + task, Toast.LENGTH_SHORT).show();
        });

        rvTasks.setLayoutManager(new LinearLayoutManager(this));
        rvTasks.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> addTask());
        fabAdd.setOnClickListener(v -> addTask());
    }

    private void addTask() {
        String newTask = etTask.getText().toString().trim();
        if (!newTask.isEmpty()) {
            taskList.add(newTask);
            saveAndRefresh();
            etTask.getText().clear();

            // Hide keyboard
            InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.hideSoftInputFromWindow(etTask.getWindowToken(), 0);
            }

            Toast.makeText(this, "Added: " + newTask, Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Task cannot be empty", Toast.LENGTH_SHORT).show();
        }
    }

    private void saveAndRefresh() {
        TaskStorage.saveTasks(this, taskList);
        adapter.updateData(taskList);
    }
}