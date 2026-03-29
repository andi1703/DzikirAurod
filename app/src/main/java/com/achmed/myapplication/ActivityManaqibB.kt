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
import kotlinx.android.synthetic.main.activity_manaqib_b.*
import kotlinx.android.synthetic.main.activity_syair_burdah.*
import kotlinx.android.synthetic.main.activity_syair_burdah.toolbar
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.nio.charset.StandardCharsets

class ActivityManaqibB : AppCompatActivity() {

    lateinit var adapterManaqibB: AdapterManaqibB
    lateinit var modelManaqibA: ModelManaqibA
    var modelManaqibB: MutableList<ModelManaqibB> = ArrayList()
    var strName: String? = null
    var strDoa: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_manaqib_b)

        //set transparent statusbar
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
                    View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        }
        if (Build.VERSION.SDK_INT >= 21) {
            ActivityManaqibB.setWindowFlag(
                this,
                WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS,
                false
            )
            window.statusBarColor = Color.TRANSPARENT
        }

        setSupportActionBar(toolbar)
        assert(supportActionBar != null)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        modelManaqibA = intent.getSerializableExtra(LIST_BAB) as ModelManaqibA
        if (modelManaqibA != null) {
            strName = modelManaqibA.strName
            strDoa = modelManaqibA.strDoa

            tvBabMnqb.setText(strName)
            tvDoaManaqib.setText(strDoa)

            adapterManaqibB = AdapterManaqibB(this, modelManaqibB)

            if (this.resources.configuration.orientation == Configuration.ORIENTATION_PORTRAIT) {
                rvManaqibB.setLayoutManager(GridLayoutManager(this, 1))
            } else {
                rvManaqibB.setLayoutManager(GridLayoutManager(this, 1))
            }

            rvManaqibB.setAdapter(adapterManaqibB)
            rvManaqibB.setHasFixedSize(true)

            getListBabMnb()
        }
    }

    private fun getListBabMnb() {
        try {
            val stream = assets.open("manaqib.json")
            val size = stream.available()
            val buffer = ByteArray(size)
            stream.read(buffer)
            stream.close()
            val strContent = String(buffer, StandardCharsets.UTF_8)
            try {
                val jsonObject = JSONObject(strContent)
                val jsonArray = jsonObject.getJSONArray("datamanaqib")
                for (i in 0 until jsonArray.length()) {
                    val jsonObjectData = jsonArray.getJSONObject(i)
                    if (jsonObjectData.getString("name") == strName) {
                        val jsonArrayMnqbB = jsonObjectData.getJSONArray("jawahirulmaani")
                        for (j in 0 until jsonArrayMnqbB.length()) {
                            val dataApi = ModelManaqibB()
                            val objectManaqib = jsonArrayMnqbB.getJSONObject(j)
                            dataApi.strId = objectManaqib.getString("id")
                            dataApi.strArab = objectManaqib.getString("arab")
                            modelManaqibB.add(dataApi)
                        }
                    }
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        } catch (ignored: IOException) {
            Toast.makeText(
                this@ActivityManaqibB,
                "Oops, ada yang tidak beres. Coba ulangi beberapa saat lagi.",
                Toast.LENGTH_SHORT
            ).show()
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
