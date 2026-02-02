package com.pals.tallykey


import android.content.Context
import android.os.Bundle
import android.util.Base64
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import java.io.UnsupportedEncodingException
import java.math.BigInteger
import java.nio.charset.StandardCharsets
import java.security.MessageDigest
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_activity)

        val cmdSubmit = findViewById<Button>(R.id.cmd_submit)
        cmdSubmit.setOnClickListener {
            // Only runs if there is a view that is currently focused
            this.currentFocus?.let {
                view -> val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as? InputMethodManager
                imm?.hideSoftInputFromWindow(view.windowToken, 0)
            }
            generateKey(it)
        }
//        getDate()
    }

    fun generateKey(view: View) {
        val edtImei = findViewById<EditText>(R.id.edt_imei)
        val txtKey = findViewById<TextView>(R.id.txt_key)
        val imei = edtImei.text.toString()
        txtKey.text = generateMd5(imei) + "##" + encrypt(getDate(10).trim())

        System.out.println(getDate(10))
        System.out.println("Encrypted Key: " + encrypt(getDate(10).trim()))
        System.out.println("Decrypted Key:" + decrypt(encrypt(getDate(10).trim())))
//        System.out.println(encrypt("KALPEN"))
//        System.out.println(decrypt(encrypt("KALPEN")))
    }

    fun generateMd5(input: String): String {
        val md5: MessageDigest =
            MessageDigest.getInstance("MD5")
        md5.update(StandardCharsets.UTF_8.encode(input))
        return String.format("%032x", BigInteger(1, md5.digest()))
    }

    fun getDate(days: Int)  :String {
        val calendar: Calendar = Calendar.getInstance()
        calendar.time = Date()
        calendar.add(Calendar.DATE, days)
        return  SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(calendar.time)
    }

    // https://stackoverflow.com/a/12081228
    fun encrypt(text: String): String? {
        try {
// Sending side
            var data: ByteArray? = null
            try {
                data = text.toByteArray(charset("UTF-8"))
            } catch (e1: UnsupportedEncodingException) {
                e1.printStackTrace()
            }
            return Base64.encodeToString(data, Base64.DEFAULT)
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    fun decrypt(text: String?): String? {
        val data1 = Base64.decode(text, Base64.DEFAULT)
        var text1: String? = null
        try {
            text1 = String(data1, charset("UTF-8"))
        } catch (e: UnsupportedEncodingException) {
            e.printStackTrace()
        }
        return text1
    }


}