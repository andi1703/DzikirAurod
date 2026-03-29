package com.achmed.myapplication

import android.app.Activity
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.view.WindowManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import java.io.IOException
import java.nio.charset.StandardCharsets
import kotlinx.android.synthetic.main.activity_rotib.*
import org.json.JSONException
import org.json.JSONObject

class ActivityRotib : AppCompatActivity() {

    var modelRotib: MutableList<ModelRotib> = ArrayList()
    lateinit var adapterRotib: AdapterRotib

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rotib)

        // set transparent statusbar
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        }
        if (Build.VERSION.SDK_INT >= 21) {
            setWindowFlag(this, WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, false)
            window.statusBarColor = Color.TRANSPARENT
        }

        adapterRotib = AdapterRotib(this, modelRotib)
        rvRotib.setLayoutManager(LinearLayoutManager(this))
        rvRotib.setAdapter(adapterRotib)
        rvRotib.setHasFixedSize(true)

        setSupportActionBar(toolbar)
        assert(supportActionBar != null)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        getListRotib()
    }

    private fun getListRotib() {
        try {
            val stream = assets.open("DataRotib.json")
            val size = stream.available()
            val buffer = ByteArray(size)
            stream.read(buffer)
            stream.close()
            val strContent = String(buffer, StandardCharsets.UTF_8)
            try {
                val jsonObject = JSONObject(strContent)
                val jsonArray = jsonObject.getJSONArray("datarotib")
                for (i in 0 until jsonArray.length()) {
                    val dataApi = ModelRotib()
                    val jsonObjectData = jsonArray.getJSONObject(i)
                    dataApi.strId = jsonObjectData.getString("id")
                    dataApi.strName = jsonObjectData.getString("name")
                    modelRotib.add(dataApi)
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        } catch (ignored: IOException) {
            Toast.makeText(
                            this@ActivityRotib,
                            "Oops, ada yang tidak beres. Coba ulangi beberapa saat lagi.",
                            Toast.LENGTH_SHORT
                    )
                    .show()
        }
    }

    companion object {
        fun setWindowFlag(activity: Activity, bits: Int, on: Boolean) {
            val window = activity.window
            val layoutParams = window.attributes
            if (on) {
                layoutParams.flags = layoutParams.flags or bits
            } else {
                layoutParams.flags = layoutParams.flags and bits.inv()
            }
            window.attributes = layoutParams
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
