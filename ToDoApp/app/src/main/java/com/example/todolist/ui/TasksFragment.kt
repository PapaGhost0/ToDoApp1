package com.example.todolist.ui

import android.app.TimePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todolist.data.Task
import com.example.todolist.data.ToDoViewModel
import com.example.todolist.databinding.FragmentTasksBinding
import com.example.todolist.notifications.TaskReminderScheduler
import java.util.*

class TasksFragment : Fragment() {
    private var _b: FragmentTasksBinding? = null
    private val b get() = _b!!
    private val vm: ToDoViewModel by activityViewModels()
    private val adapter = TasksAdapter()
    private var listId: Long = 0

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _b = FragmentTasksBinding.inflate(inflater, container, false)

        listId = arguments?.getLong("listId") ?: 0L

        b.rvTasks.layoutManager = LinearLayoutManager(requireContext())
        b.rvTasks.adapter = adapter

        vm.tasks.observe(viewLifecycleOwner) {
            adapter.submitList(it.filter { t -> t.listId == listId })
        }

        b.btnAddTask.setOnClickListener {
            val text = b.edtTask.text.toString()
            if (text.isNotBlank()) {
                val now = Calendar.getInstance()
                TimePickerDialog(requireContext(), { _, h, m ->
                    now.set(Calendar.HOUR_OF_DAY, h)
                    now.set(Calendar.MINUTE, m)
                    val task = Task(listId = listId, name = text, time = now.timeInMillis)
                    vm.addTask(task)
                    TaskReminderScheduler.schedule(requireContext(), task)
                    b.edtTask.text?.clear()
                }, now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE), true).show()
            }
        }

        vm.loadTasks(listId)
        return b.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
