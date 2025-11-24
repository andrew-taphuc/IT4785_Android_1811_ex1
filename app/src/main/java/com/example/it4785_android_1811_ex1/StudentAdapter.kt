package com.example.it4785_android_1811_ex1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.TextView

class StudentAdapter(
    private val students: MutableList<Student>,
    private val onDeleteClick: (Int) -> Unit,
    private val onItemClick: (Int) -> Unit
) : BaseAdapter() {

    override fun getCount(): Int = students.size

    override fun getItem(position: Int): Student = students[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(parent?.context)
            .inflate(R.layout.item_student, parent, false)

        val student = students[position]
        val tvHoTen = view.findViewById<TextView>(R.id.tvHoTen)
        val tvMSSV = view.findViewById<TextView>(R.id.tvMSSV)
        val btnDelete = view.findViewById<Button>(R.id.btnDelete)

        tvHoTen.text = student.hoTen
        tvMSSV.text = "MSSV: ${student.mssv}"

        btnDelete.setOnClickListener {
            onDeleteClick(position)
        }

        view.setOnClickListener {
            onItemClick(position)
        }

        return view
    }
}

