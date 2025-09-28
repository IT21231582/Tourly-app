package com.example.tourly.ui.settings
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
class DeleteAccountActivity: AppCompatActivity(){
    override fun onCreate(b:Bundle?){
        super.onCreate(b)
        AlertDialog.Builder(this)
            .setTitle("Delete Account")
            .setMessage("This is a prototype screen. Implement deletion later.")
            .setPositiveButton("OK"){ d,_ -> d.dismiss(); finish() }
            .show()
    }
}
