package com.tkgroup.mvapps

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import com.google.firebase.auth.FirebaseAuth

class MainActivity : Activity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.WHITE)
        }

        val title = TextView(this).apply {
            text = "MV-APPS"
            textSize = 30f
            setTextColor(Color.rgb(20, 70, 120))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Super Board Market Visit App"
            textSize = 16f
            gravity = Gravity.CENTER
        }

        val email = EditText(this).apply {
            hint = "Email Address"
            inputType = 33
        }

        val password = EditText(this).apply {
            hint = "Password"
            inputType = 129
        }

        val login = Button(this).apply {
            text = "LOGIN"
            setOnClickListener {
                val e = email.text.toString().trim()
                val p = password.text.toString()

                if (e.isEmpty() || p.isEmpty()) {
                    Toast.makeText(
                        this@MainActivity,
                        "Email ও Password দাও",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    auth.signInWithEmailAndPassword(e, p)
                        .addOnSuccessListener {
                            Toast.makeText(
                                this@MainActivity,
                                "Login Successful",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                        .addOnFailureListener {
                            Toast.makeText(
                                this@MainActivity,
                                "Login Failed: ${it.message}",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                }
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(email)
        layout.addView(password)
        layout.addView(login)

        setContentView(layout)
    }
}
