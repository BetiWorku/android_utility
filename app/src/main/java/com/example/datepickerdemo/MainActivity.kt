package com.example.datepickerdemo

import android.annotation.SuppressLint
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showBasicsPage()
    }

    private fun showBasicsPage() {
        setContentView(R.layout.layout_basics)
        val btnNext = findViewById<Button>(R.id.btn_next)
        btnNext.setOnClickListener {
            showSelectionPage()
        }
    }

    private fun showSelectionPage() {
        setContentView(R.layout.layout_selection)
        val btnNext = findViewById<Button>(R.id.btn_next)
        val cbAgree = findViewById<CheckBox>(R.id.cb_agree)
        val spinner = findViewById<Spinner>(R.id.spinner)

        val categories = arrayOf("Student", "Teacher", "Professional", "Guest")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        btnNext.setOnClickListener {
            if (cbAgree.isChecked) {
                showPickersPage()
            } else {
                Toast.makeText(this, "You must agree to the terms to continue!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun showPickersPage() {
        setContentView(R.layout.layout_pickers)

        val btnShowDate = findViewById<Button>(R.id.btn_show_date)
        val datePicker = findViewById<DatePicker>(R.id.date_picker)
        val timePicker = findViewById<TimePicker>(R.id.time_picker)
        val scrollView = findViewById<ScrollView>(R.id.picker_scroll_view)

        val touchListener = View.OnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN, MotionEvent.ACTION_MOVE -> {
                    scrollView.requestDisallowInterceptTouchEvent(true)
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    scrollView.requestDisallowInterceptTouchEvent(false)
                }
            }
            false 
        }

        setTouchListenerToAllChildren(datePicker, touchListener)
        setTouchListenerToAllChildren(timePicker, touchListener)

        btnShowDate.setOnClickListener {
            val day = datePicker.dayOfMonth
            val month = datePicker.month + 1
            val year = datePicker.year
            
            val hour = timePicker.hour
            val minute = timePicker.minute

            val message = "Selected: $day/$month/$year at $hour:$minute"
            Toast.makeText(this, message, Toast.LENGTH_LONG).show()
        }
    }

    private fun setTouchListenerToAllChildren(view: View, listener: View.OnTouchListener) {
        if (view is ViewGroup) {
            for (i in 0 until view.childCount) {
                setTouchListenerToAllChildren(view.getChildAt(i), listener)
            }
        }
        view.setOnTouchListener(listener)
    }
}
