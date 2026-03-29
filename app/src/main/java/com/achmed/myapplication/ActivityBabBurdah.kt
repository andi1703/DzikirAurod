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
import com.achmed.burdah26.model.ModelBabBurdah
import com.achmed.myapplication.MainActivity.Companion.setWindowFlag
import kotlinx.android.synthetic.main.activity_bab_burdah.*
import kotlinx.android.synthetic.main.activity_bab_burdah.toolbar
import kotlinx.android.synthetic.main.activity_rotib.*
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.nio.charset.StandardCharsets

class ActivityBabBurdah : AppCompatActivity() {

    var modelBabBurdah: MutableList<ModelBabBurdah> = ArrayList()
    lateinit var adapterBabBurdah: AdapterBabBurdah

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bab_burdah)

        //set transparent statusbar
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
                    View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        }
        if (Build.VERSION.SDK_INT >= 21) {
            setWindowFlag(this, WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, false)
            window.statusBarColor = Color.TRANSPARENT
        }

        //set data adapter to recyclerview
        adapterBabBurdah = AdapterBabBurdah(this, modelBabBurdah)
        rvListBurdah.setLayoutManager(LinearLayoutManager(this))
        rvListBurdah.setAdapter(adapterBabBurdah)
        rvListBurdah.setHasFixedSize(true)

        //BackButton
        setSupportActionBar(toolbar)
        assert(supportActionBar != null)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        //method get data Syair Burdah
        getSyairBurdah()
    }

    private fun getSyairBurdah() {
        try {
            val stream = assets.open("BurdahAlmadih.json")
            val size = stream.available()
            val buffer = ByteArray(size)
            stream.read(buffer)
            stream.close()
            val strContent = String(buffer, StandardCharsets.UTF_8)
            try {
                val jsonObject = JSONObject(strContent)
                val jsonArray = jsonObject.getJSONArray("databurdah")
                for (i in 0 until jsonArray.length()) {
                    val dataApi = ModelBabBurdah()
                    val jsonObjectData = jsonArray.getJSONObject(i)
                    dataApi.strId = jsonObjectData.getString("id")
                    dataApi.strName = jsonObjectData.getString("name")
                    dataApi.strPasal = jsonObjectData.getString("pasal")
                    dataApi.strJudul = jsonObjectData.getString("judul")
                    dataApi.strTerjemah = jsonObjectData.getString("terjemah")
                    dataApi.strTentang = jsonObjectData.getString("tentang")
                    modelBabBurdah.add(dataApi)
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        } catch (ignored: IOException) {
            Toast.makeText(this@ActivityBabBurdah,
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