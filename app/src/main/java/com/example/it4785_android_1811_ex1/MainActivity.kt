package com.example.it4785_android_1811_ex1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var edtHoTen: EditText
    private lateinit var edtMSSV: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnUpdate: Button
    private lateinit var lvSinhVien: ListView

    private val students = mutableListOf<Student>()
    private lateinit var adapter: StudentAdapter
    private var selectedPosition = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupAdapter()
        setupListeners()
    }

    private fun initViews() {
        edtHoTen = findViewById(R.id.edtHoTen)
        edtMSSV = findViewById(R.id.edtMSSV)
        btnAdd = findViewById(R.id.btnAdd)
        btnUpdate = findViewById(R.id.btnUpdate)
        lvSinhVien = findViewById(R.id.lvSinhVien)
    }

    private fun setupAdapter() {
        adapter = StudentAdapter(
            students = students,
            onDeleteClick = { position ->
                deleteStudent(position)
            },
            onItemClick = { position ->
                selectStudent(position)
            }
        )
        lvSinhVien.adapter = adapter
    }

    private fun setupListeners() {
        btnAdd.setOnClickListener {
            addStudent()
        }

        btnUpdate.setOnClickListener {
            updateStudent()
        }
    }

    private fun addStudent() {
        val hoTen = edtHoTen.text.toString().trim()
        val mssv = edtMSSV.text.toString().trim()

        if (hoTen.isEmpty() || mssv.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            return
        }

        // Kiểm tra MSSV đã tồn tại chưa
        if (students.any { it.mssv == mssv }) {
            Toast.makeText(this, "MSSV đã tồn tại", Toast.LENGTH_SHORT).show()
            return
        }

        val student = Student(hoTen, mssv)
        students.add(student)
        adapter.notifyDataSetChanged()

        // Xóa dữ liệu trong EditText
        edtHoTen.text.clear()
        edtMSSV.text.clear()

        Toast.makeText(this, "Đã thêm sinh viên thành công", Toast.LENGTH_SHORT).show()
    }

    private fun deleteStudent(position: Int) {
        if (position >= 0 && position < students.size) {
            students.removeAt(position)
            adapter.notifyDataSetChanged()

            // Nếu xóa phần tử đang được chọn, reset selection
            if (selectedPosition == position) {
                selectedPosition = -1
                edtHoTen.text.clear()
                edtMSSV.text.clear()
                btnUpdate.isEnabled = false
            } else if (selectedPosition > position) {
                selectedPosition--
            }

            Toast.makeText(this, "Đã xóa sinh viên", Toast.LENGTH_SHORT).show()
        }
    }

    private fun selectStudent(position: Int) {
        if (position >= 0 && position < students.size) {
            selectedPosition = position
            val student = students[position]
            edtHoTen.setText(student.hoTen)
            edtMSSV.setText(student.mssv)
            btnUpdate.isEnabled = true
        }
    }

    private fun updateStudent() {
        if (selectedPosition < 0 || selectedPosition >= students.size) {
            Toast.makeText(this, "Vui lòng chọn sinh viên để cập nhật", Toast.LENGTH_SHORT).show()
            return
        }

        val hoTen = edtHoTen.text.toString().trim()
        val mssv = edtMSSV.text.toString().trim()

        if (hoTen.isEmpty() || mssv.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            return
        }

        // Kiểm tra MSSV có bị trùng với sinh viên khác không
        val currentStudent = students[selectedPosition]
        if (mssv != currentStudent.mssv && students.any { it.mssv == mssv }) {
            Toast.makeText(this, "MSSV đã tồn tại", Toast.LENGTH_SHORT).show()
            return
        }

        // Cập nhật thông tin
        currentStudent.hoTen = hoTen
        currentStudent.mssv = mssv
        adapter.notifyDataSetChanged()

        Toast.makeText(this, "Đã cập nhật thông tin sinh viên", Toast.LENGTH_SHORT).show()
    }
}
