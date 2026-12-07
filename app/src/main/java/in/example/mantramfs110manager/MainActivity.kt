package in.example.mantramfs110manager

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private lateinit var status: TextView
    private lateinit var version: TextView
    private val blue = Color.rgb(17, 48, 75)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = blue
        window.navigationBarColor = blue

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(20), dp(20), dp(24))
            setBackgroundColor(Color.rgb(245, 248, 251))
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(20), dp(18), dp(20))
            setBackgroundColor(blue)
        }
        header.addView(label("MANTRA", 13, Color.rgb(125, 211, 252), true))
        header.addView(label("L1 Device Manager", 25, Color.WHITE, true))
        header.addView(label("MFS110 L1 • Android utility", 13, Color.LTGRAY, false))
        page.addView(header)

        status = label("●  Device status: Not connected / Not checked", 15, blue, true)
        status.setPadding(0, dp(20), 0, dp(6))
        page.addView(status)
        version = label("Framework / RD Service version: Not checked", 13, Color.DKGRAY, false)
        page.addView(version)

        page.addView(section("DEVICE"))
        addAction(page, "Check device status", "Checks integration readiness. Actual detection needs Mantra's official SDK/RD API.") {
            status.text = "●  Device status: SDK integration required"
        }
        addAction(page, "Check framework / RD version", "Version cannot be read until the official Mantra API is integrated.") {
            version.text = "Framework / RD Service version: Requires official Mantra API"
        }

        page.addView(section("FRAMEWORK"))
        addAction(page, "Download official framework", "Opens Mantra's official download portal. Select MFS110 L1 and the matching package.") {
            openUrl("https://download.mantratecapp.com/")
        }
        addAction(page, "Update / Reinstall framework", "Use only the official, signed Mantra installer for your exact device and OS. This app does not flash firmware.") {
            showInfo("Safe update process", "Download the package from Mantra's official portal, verify model/version, then run the official installer. Direct in-app update will be added after SDK/API approval.")
        }

        page.addView(section("RESET & SUPPORT"))
        addAction(page, "Device reset / re-registration", "No generic reset command is assumed. Follow Mantra's approved reset or re-registration procedure.") {
            showInfo("Reset requires official procedure", "This starter does not issue undocumented reset commands or bypass RD registration. Add the Mantra-approved workflow after receiving its documentation.")
        }
        addAction(page, "RD Service help", "Opens the Mantra support/download page.") {
            openUrl("https://download.mantratecapp.com/")
        }
        addAction(page, "About this app", "Starter app version 1.0.0. Device operations are pending official Mantra integration.") {
            showInfo("About", "Mantra L1 Device Manager\\nVersion 1.0.0\\nAndroid starter build. Real device detection, version reading, update and reset require Mantra-authorized SDK/API.")
        }

        val note = label("Important: RD Service, framework and device firmware are different components. Do not disconnect the scanner during an official firmware update.", 12, Color.rgb(90, 101, 112), false)
        note.setPadding(0, dp(18), 0, 0)
        page.addView(note)

        val scroll = ScrollView(this).apply { addView(page) }
        setContentView(scroll)
    }

    private fun section(text: String) = label(text, 12, Color.rgb(30, 108, 150), true).apply {
        setPadding(0, dp(22), 0, dp(8))
    }

    private fun label(text: String, size: Int, color: Int, bold: Boolean) = TextView(this).apply {
        this.text = text
        textSize = size.toFloat()
        setTextColor(color)
        if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
    }

    private fun addAction(parent: LinearLayout, title: String, detail: String, action: () -> Unit) {
        val button = Button(this).apply {
            text = title
            isAllCaps = false
            textSize = 15f
            gravity = Gravity.CENTER_VERTICAL
            setOnClickListener { action() }
        }
        parent.addView(button, LinearLayout.LayoutParams(-1, dp(54)).apply { bottomMargin = dp(5) })
    }

    private fun showInfo(title: String, message: String) {
        android.app.AlertDialog.Builder(this)
            .setTitle(title).setMessage(message)
            .setPositiveButton("OK", null).show()
    }

    private fun openUrl(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (_: Exception) {
            showInfo("Cannot open link", url)
        }
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
