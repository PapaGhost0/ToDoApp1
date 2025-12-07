package com.example.todolist.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.todolist.data.ToDoList
import com.example.todolist.databinding.ItemListBinding

class ListsAdapter(
    private val onClick: (ToDoList) -> Unit
) : ListAdapter<ToDoList, ListsAdapter.Holder>(Diff()) {

    class Holder(val binding: ItemListBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        Holder(ItemListBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = getItem(position)
        holder.binding.txtListName.text = item.name
        holder.itemView.setOnClickListener { onClick(item) }
    }

    class Diff : DiffUtil.ItemCallback<ToDoList>() {
        override fun areItemsTheSame(o: ToDoList, n: ToDoList) = o.id == n.id
        override fun areContentsTheSame(o: ToDoList, n: ToDoList) = o == n
    }
}
