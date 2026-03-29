package com.achmed.myapplication

import android.app.Activity
import android.graphics.Color
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.view.WindowManager
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.android.synthetic.main.activity_dzikir_sholat.*
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.nio.charset.StandardCharsets



class ActivityDzikirSholat : AppCompatActivity() {

    var modelDzikirSholat: MutableList<ModelDzikirSholat> = ArrayList ()
    lateinit var adapterDzikirSholat: AdapterDzikirSholat

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dzikir_sholat)

        //set transparent statusbar
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
                    View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        }
        if (Build.VERSION.SDK_INT >= 21) {
            ActivityBabBurdah.setWindowFlag(
                this,
                WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS,
                false
            )
            window.statusBarColor = Color.TRANSPARENT
        }

        //set data adapter to recyclerview
        adapterDzikirSholat = AdapterDzikirSholat(this, modelDzikirSholat)
        rvDzikirSholat.setLayoutManager(LinearLayoutManager(this))
        rvDzikirSholat.setAdapter(adapterDzikirSholat)
        rvDzikirSholat.setHasFixedSize(true)

        setSupportActionBar(toolbar)
        assert(supportActionBar != null)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        getListDzikirSholat()

    }

    private fun getListDzikirSholat() {
        try {
            val stream = assets.open("dzikirsholat.json")
            val size = stream.available()
            val buffer = ByteArray(size)
            stream.read(buffer)
            stream.close()
            val strContent = String(buffer, StandardCharsets.UTF_8)
            try {
                val jsonObject = JSONObject(strContent)
                val jsonArray = jsonObject.getJSONArray("dzikirbadasholat")
                for (i in 0 until jsonArray.length()) {
                    val dataApi = ModelDzikirSholat()
                    val jsonObjectData = jsonArray.getJSONObject(i)
                    dataApi.strIdDzikir = jsonObjectData.getString("id")
                    dataApi.strArabDzikir = jsonObjectData.getString("arab")
                    modelDzikirSholat.add(dataApi)
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        } catch (ignored: IOException) {
            Toast.makeText(this@ActivityDzikirSholat,
                "Oops, ada yang tidak beres. Coba ulangi beberapa saat lagi.", Toast.LENGTH_SHORT).show()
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