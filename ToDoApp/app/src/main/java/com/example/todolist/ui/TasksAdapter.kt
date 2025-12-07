package com.example.todolist.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.todolist.data.Task
import com.example.todolist.databinding.ItemTaskBinding

class TasksAdapter : ListAdapter<Task, TasksAdapter.Holder>(Diff()) {

    class Holder(val binding: ItemTaskBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        Holder(ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = getItem(position)
        holder.binding.txtTaskName.text = item.name
    }

    class Diff : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(o: Task, n: Task) = o.id == n.id
        override fun areContentsTheSame(o: Task, n: Task) = o == n
    }
}
