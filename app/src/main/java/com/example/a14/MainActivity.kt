package com.example.a14

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var tvResult: TextView

    var current = ""
    var oper = ""
    var num1 = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.calculator)

        tvResult = findViewById(R.id.tvResult)

        val buttons = intArrayOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6,
            R.id.btn7, R.id.btn8, R.id.btn9,
            R.id.btnDot,
            R.id.btnAdd, R.id.btnSub, R.id.btnMult, R.id.btnDiv,
            R.id.btnEqual, R.id.btnAC, R.id.btnDel
        )

        for (id in buttons) {
            findViewById<Button>(id).setOnClickListener(this)
        }
    }

    override fun onClick(v: View) {
        val b = v as Button
        val text = b.text.toString()

        when (v.id) {


            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6,
            R.id.btn7, R.id.btn8, R.id.btn9 -> {
                current += text
                tvResult.text = current
            }

            R.id.btnDot -> {
                if (!current.contains(".")) {
                    current += "."
                    tvResult.text = current
                }
            }

            R.id.btnAdd, R.id.btnSub, R.id.btnMult, R.id.btnDiv -> {
                if (current.isNotEmpty()) {
                    num1 = current.toDouble()
                    current = ""

                    oper = when (v.id) {
                        R.id.btnAdd -> "+"
                        R.id.btnSub -> "-"
                        R.id.btnMult -> "*"
                        else -> "/"
                    }
                }
            }

            // равно
            R.id.btnEqual -> {
                if (current.isNotEmpty()) {
                    val num2 = current.toDouble()
                    var result = 0.0

                    when (oper) {
                        "+" -> result = num1 + num2
                        "-" -> result = num1 - num2
                        "*" -> result = num1 * num2
                        "/" -> {
                            if (num2 == 0.0) {
                                tvResult.text = "Ошибка"
                                return
                            }
                            result = num1 / num2
                        }
                    }

                    tvResult.text = result.toString()
                    current = result.toString()
                }
            }

            R.id.btnAC -> {
                current = ""
                num1 = 0.0
                oper = ""
                tvResult.text = "0"
            }

            R.id.btnDel -> {
                if (current.isNotEmpty()) {
                    current = current.dropLast(1)
                    tvResult.text = if (current.isEmpty()) "0" else current
                }
            }
        }
    }
}