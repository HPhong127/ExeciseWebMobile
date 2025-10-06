package com.example.bttuan2   // <-- THAY bằng package của bạn nếu khác

import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtNumber = findViewById<EditText>(R.id.edtNumber)
        val btnCreate = findViewById<Button>(R.id.btnCreate)
        val tvError = findViewById<TextView>(R.id.tvError)
        val listContainer = findViewById<LinearLayout>(R.id.listContainer)

        btnCreate.setOnClickListener {
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(edtNumber.windowToken, 0)

            listContainer.removeAllViews()
            tvError.visibility = View.GONE

            val input = edtNumber.text.toString().trim()

            if (input.isEmpty() || !input.all { it.isDigit() }) {
                tvError.text = "Dữ liệu bạn nhập không hợp lệ"
                tvError.visibility = View.VISIBLE
                return@setOnClickListener
            }

            val n = try {
                input.toInt()
            } catch (e: NumberFormatException) {
                tvError.text = "Dữ liệu bạn nhập không hợp lệ"
                tvError.visibility = View.VISIBLE
                return@setOnClickListener
            }

            if (n <= 0) {
                tvError.text = "Nhập số lớn hơn 0"
                tvError.visibility = View.VISIBLE
                return@setOnClickListener
            }

            val MAX = 50
            if (n > MAX) {
                tvError.text = "Tối đa $MAX phần tử"
                tvError.visibility = View.VISIBLE
                return@setOnClickListener
            }

            for (i in 1..n) {
                val b = Button(this)
                val lp = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    dpToPx(48)
                )
                lp.topMargin = dpToPx(12)
                b.layoutParams = lp
                b.text = i.toString()
                b.setBackgroundResource(R.drawable.rounded_red)
                b.setTextColor(ContextCompat.getColor(this, R.color.white))
                b.setOnClickListener {
                    Toast.makeText(this, "Bạn bấm ${b.text}", Toast.LENGTH_SHORT).show()
                }
                listContainer.addView(b)
            }
        }
    }

    private fun dpToPx(dp: Int): Int {
        return (dp * resources.displayMetrics.density).toInt()
    }
}
