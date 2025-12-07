package com.example.todolist.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todolist.data.ToDoList
import com.example.todolist.data.ToDoViewModel
import com.example.todolist.databinding.FragmentListsBinding

class ListsFragment : Fragment() {
    private var _b: FragmentListsBinding? = null
    private val b get() = _b!!
    private val vm: ToDoViewModel by activityViewModels()
    private val adapter = ListsAdapter { list ->
        val action = ListsFragmentDirections.actionListsToTasks(list.id)
        requireActivity().findNavController(R.id.nav_host).navigate(action)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _b = FragmentListsBinding.inflate(inflater, container, false)
        b.rvLists.layoutManager = LinearLayoutManager(requireContext())
        b.rvLists.adapter = adapter

        vm.lists.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }

        b.btnAddList.setOnClickListener {
            vm.addList(ToDoList(name = "Новый список"))
        }

        return b.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
