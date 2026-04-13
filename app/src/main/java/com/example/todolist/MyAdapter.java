package com.example.todolist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.ViewHolder> {
    private List<String> tasks;
    private final OnDeleteClickListener deleteListener;

    // Callback interface for delete
    public interface OnDeleteClickListener {
        void onDeleteClick(String task);
    }

    // Constructor
    public MyAdapter(List<String> tasks, OnDeleteClickListener listener) {
        this.tasks = tasks;
        this.deleteListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String task = tasks.get(position);
        holder.tvTask.setText(task);
        holder.btnDelete.setOnClickListener(v -> deleteListener.onDeleteClick(task));
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    // Refresh data
    public void updateData(List<String> newTasks) {
        this.tasks = newTasks;
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTask;
        ImageButton btnDelete;

        ViewHolder(View itemView) {
            super(itemView);
            tvTask = itemView.findViewById(R.id.tvTask);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}