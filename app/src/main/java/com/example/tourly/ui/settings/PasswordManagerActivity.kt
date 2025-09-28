package com.example.tourly.ui.settings

import android.os.Bundle
import android.text.InputType
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.tourly.R

class PasswordManagerActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_password_manager)

        // Back
        findViewById<ImageButton?>(R.id.btnBack)?.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Fields
        val etCurrent = findViewById<EditText>(R.id.etCurrent)
        val etNew = findViewById<EditText>(R.id.etNew)
        val etConfirm = findViewById<EditText>(R.id.etConfirm)

        // Toggle helpers
        fun toggle(edit: EditText, button: ImageButton) {
            val pwType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            val visibleType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            val showing = edit.inputType == visibleType
            if (showing) {
                edit.inputType = pwType
                button.setImageResource(R.drawable.ic_visibility_off_24)
            } else {
                edit.inputType = visibleType
                button.setImageResource(R.drawable.ic_visibility_24)
            }
            edit.setSelection(edit.text?.length ?: 0)
        }

        findViewById<ImageButton>(R.id.toggleCurrent).setOnClickListener { toggle(etCurrent, it as ImageButton) }
        findViewById<ImageButton>(R.id.toggleNew).setOnClickListener { toggle(etNew, it as ImageButton) }
        findViewById<ImageButton>(R.id.toggleConfirm).setOnClickListener { toggle(etConfirm, it as ImageButton) }

        // Forgot Password (prototype)
        findViewById<TextView>(R.id.tvForgot).setOnClickListener {
            Toast.makeText(this, "Forgot password flow (prototype)", Toast.LENGTH_SHORT).show()
        }

        // Change Password (prototype validation)
        findViewById<Button>(R.id.btnChange).setOnClickListener {
            val newP = etNew.text.toString()
            val conf = etConfirm.text.toString()
            if (newP.isBlank() || conf.isBlank()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else if (newP != conf) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Password changed (prototype)", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
