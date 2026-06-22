package com.prototype.to_dolist;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    Context context;
    ArrayList<Task> taskList;
    DBHelper dbHelper;

    public TaskAdapter(Context context, ArrayList<Task> taskList, DBHelper dbHelper) {
        this.context = context;
        this.taskList = taskList;
        this.dbHelper = dbHelper;
    }

    public class TaskViewHolder extends RecyclerView.ViewHolder {

        CheckBox checkTask;
        TextView txtTask;
        ImageButton btnEdit, btnDelete;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);

            checkTask = itemView.findViewById(R.id.checkTask);
            txtTask = itemView.findViewById(R.id.txtTask);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.task_items, parent, false);

        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {

        Task task = taskList.get(position);

        holder.txtTask.setText(task.getItem());
        holder.checkTask.setChecked(task.isCompleted());

        holder.checkTask.setOnCheckedChangeListener((buttonView, isChecked) -> {
            task.setCompleted(isChecked);
            dbHelper.updateStatus(task.getId(), isChecked);
        });

        holder.btnDelete.setOnClickListener(v -> {

            int currentPosition = holder.getAdapterPosition();

            if (currentPosition != RecyclerView.NO_POSITION) {
                dbHelper.deleteTask(task.getId());
                taskList.remove(currentPosition);
                notifyItemRemoved(currentPosition);
            }
        });

        holder.btnEdit.setOnClickListener(v -> {

            EditText editText = new EditText(context);
            editText.setText(task.getItem());

            new AlertDialog.Builder(context)
                    .setTitle("Edit Task")
                    .setView(editText)
                    .setPositiveButton("Save", (dialog, which) -> {

                        String newItem = editText.getText().toString().trim();

                        if (!newItem.isEmpty()) {
                            dbHelper.updateTask(task.getId(), newItem);
                            task.setItem(newItem);
                            notifyItemChanged(holder.getAdapterPosition());
                        }
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }
}