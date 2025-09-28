package com.example.tourly.ui.settings

import android.content.Context
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import com.example.tourly.R

class NotificationSettingActivity : AppCompatActivity() {

    private val prefs by lazy { getSharedPreferences("notif_prefs", Context.MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notification_setting)

        findViewById<ImageButton?>(R.id.btnBack)?.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // bind all switches & persist simple state
        initSwitch(R.id.swGeneral,  "general",  true)
        initSwitch(R.id.swSound,    "sound",    true)
        initSwitch(R.id.swSoundCall,"soundCall",true)
        initSwitch(R.id.swVibrate,  "vibrate",  false)
        initSwitch(R.id.swSpecial,  "special",  false)
        initSwitch(R.id.swPayments, "payments", true)
        initSwitch(R.id.swPromo,    "promo",    false)
        initSwitch(R.id.swCashback, "cashback", true)
    }

    private fun initSwitch(id: Int, key: String, def: Boolean) {
        val sw = findViewById<SwitchCompat>(id)
        sw.isChecked = prefs.getBoolean(key, def)
        sw.setOnCheckedChangeListener { _, checked ->
            prefs.edit().putBoolean(key, checked).apply()
        }
    }
}