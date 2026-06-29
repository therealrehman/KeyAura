package com.example.animatedkeyboard

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.animatedkeyboard.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = ""

        binding.btnEnable.setOnClickListener {
            startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS))
            Toast.makeText(this, "Enable KeyAura in the list and turn it ON", Toast.LENGTH_LONG).show()
        }

        binding.btnChoose.setOnClickListener {
            val imm = getSystemService(INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
            imm.showInputMethodPicker()
            Toast.makeText(this, "Select KeyAura from the picker", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_about -> {
                showAboutDialog()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun showAboutDialog() {
        val aboutText = """
KeyAura - Your Beautiful Colored Animated Keyboard

✨ Per-key unique radial gradient animations that feel alive
✨ Smooth ripple & popup effects on every tap
✨ Smart Enter key: newline in notes, Send/Search in apps
✨ Auto-switch back to letters after numbers/symbols (one-shot)
✨ Roman Urdu friendly - type naturally in English letters
✨ Long-press backspace with smooth repeat
✨ Landscape friendly - doesn't stretch, stays compact
✨ Fully accessible with TalkBack support
✨ Production ready for Play Store (add your AdMob later)

Made with ❤️ for a delightful typing experience.
Version 1.0

Swipe or scroll to explore more features in future updates!
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle(getString(R.string.about_title))
            .setMessage(aboutText)
            .setPositiveButton("Got it") { d, _ -> d.dismiss() }
            .setNegativeButton("Visit Settings") { _, _ ->
                startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS))
            }
            .show()
    }
}