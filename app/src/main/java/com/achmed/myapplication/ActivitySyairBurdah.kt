package com.achmed.myapplication

import android.app.Activity
import android.content.res.Configuration
import android.graphics.Color
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.view.WindowManager
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import com.achmed.burdah26.model.ModelBabBurdah
import com.achmed.burdah26.model.ModelSyairBurdah
import kotlinx.android.synthetic.main.activity_syair_burdah.*
import kotlinx.android.synthetic.main.list_item_burdah.*
import kotlinx.android.synthetic.main.list_item_burdah.tvPasal
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.nio.charset.StandardCharsets


class ActivitySyairBurdah : AppCompatActivity() {

    lateinit var adapterSyairBurdah: AdapterSyairBurdah
    lateinit var modelBabBurdah: ModelBabBurdah
    var modelSyairBurdah: MutableList<ModelSyairBurdah> = ArrayList()
    var strPasal: String? = null
    var strBab: String? = null
    var strJudul: String? = null
    var strTentang: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_syair_burdah)
        //set transparent statusbar
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
                    View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        }
        if (Build.VERSION.SDK_INT >= 21) {
            setWindowFlag(this, WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, false)
            window.statusBarColor = Color.TRANSPARENT
        }

        setSupportActionBar(toolbar)
        assert(supportActionBar != null)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        modelBabBurdah = intent.getSerializableExtra(LIST_BAB) as ModelBabBurdah
        if (modelBabBurdah != null) {
            strPasal = modelBabBurdah.strPasal
            strBab = modelBabBurdah.strName
            strJudul = modelBabBurdah.strJudul
            strTentang = modelBabBurdah.strTentang

            tvPasal.setText(strPasal)
            tvJudul.setText(strJudul)
            tvTerjemah.setText(strTentang)

            //set data adapter to recyclerview
            adapterSyairBurdah = AdapterSyairBurdah(this, modelSyairBurdah)

            if (this.resources.configuration.orientation == Configuration.ORIENTATION_PORTRAIT) {
                rvListBurdah.setLayoutManager(GridLayoutManager(this, 1))
            } else {
                rvListBurdah.setLayoutManager(GridLayoutManager(this, 1))
            }
            rvListBurdah.setAdapter(adapterSyairBurdah)
            rvListBurdah.setHasFixedSize(true)

            //method untuk menampilkan data syair
            getListSyair()
        }
    }

    private fun getListSyair() {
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
                    val jsonObjectData = jsonArray.getJSONObject(i)
                    if (jsonObjectData.getString("name") == strBab) {
                        val jsonArraySyair = jsonObjectData.getJSONArray("syairburdah")
                        for (j in 0 until jsonArraySyair.length()) {
                            val dataApi = ModelSyairBurdah()
                            val objectSyair = jsonArraySyair.getJSONObject(j)
                            dataApi.strId = objectSyair.getString("id")
                            dataApi.strArab = objectSyair.getString("arab")
                            dataApi.strLatin = objectSyair.getString("latin")
                            dataApi.strArti = objectSyair.getString("arti")
                            modelSyairBurdah.add(dataApi)
                        }
                    }
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        } catch (ignored: IOException) {
            Toast.makeText(this@ActivitySyairBurdah, "Oops, ada yang tidak beres. Coba ulangi beberapa saat lagi.",
                Toast.LENGTH_SHORT).show()
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    companion object {
        const val LIST_BAB = "LIST_BAB"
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

}