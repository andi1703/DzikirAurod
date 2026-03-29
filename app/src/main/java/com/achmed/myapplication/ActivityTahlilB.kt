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
import kotlinx.android.synthetic.main.activity_tahlil_b.*
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.nio.charset.StandardCharsets

class ActivityTahlilB : AppCompatActivity() {

    lateinit var adapterTahlilB: AdapterTahlilB
    lateinit var modelTahlilA: ModelTahlilA
    var modelTahlilB: MutableList<ModelTahlilB> = ArrayList()
    var strName: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tahlil_b)

        //set transparent statusbar
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility =
                View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        }
        if (Build.VERSION.SDK_INT >= 21) {
            ActivityRotib.setWindowFlag(
                this,
                WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS,
                false
            )
            window.statusBarColor = Color.TRANSPARENT
        }

        //get data intent
        modelTahlilA = intent.getSerializableExtra(ActivityTahlilB.LIST_TAHLIL) as ModelTahlilA
        if (modelTahlilA != null) {
            strName = modelTahlilA.strName

            tvBagian.setText(strName)

            //set data adapter to recyclerview
            adapterTahlilB = AdapterTahlilB(this, modelTahlilB)

            if (this.resources.configuration.orientation == Configuration.ORIENTATION_PORTRAIT) {
                rvTahlilB.setLayoutManager(GridLayoutManager(this, 1))
            } else {
                rvTahlilB.setLayoutManager(GridLayoutManager(this, 1))
            }

            rvTahlilB.setAdapter(adapterTahlilB)
            rvTahlilB.setHasFixedSize(true)

            setSupportActionBar(toolbar)
            assert(supportActionBar != null)
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
            supportActionBar?.setDisplayShowTitleEnabled(false)

            getListTahlilB()
        }
    }

    private fun getListTahlilB() {
        try {
            val stream = assets.open("tahlilziarah.json")
            val size = stream.available()
            val buffer = ByteArray(size)
            stream.read(buffer)
            stream.close()
            val strContent = String(buffer, StandardCharsets.UTF_8)
            try {
                val jsonObject = JSONObject(strContent)
                val jsonArray = jsonObject.getJSONArray("tahlil")
                for (i in 0 until jsonArray.length()) {
                    val jsonObjectData = jsonArray.getJSONObject(i)
                    if (jsonObjectData.getString("name") == strName) {
                        val jsonArrayTahlilB = jsonObjectData.getJSONArray("pasal")
                        for (j in 0 until jsonArrayTahlilB.length()) {
                            val dataApi = ModelTahlilB()
                            val objectTahlilB = jsonArrayTahlilB.getJSONObject(j)
                            dataApi.strIdTahlilB = objectTahlilB.getString("id")
                            dataApi.strArabTahlilB = objectTahlilB.getString("arab")
                            modelTahlilB.add(dataApi)
                        }
                    }
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        } catch (ignored: IOException) {
            Toast.makeText(
                this@ActivityTahlilB, "Oops, ada yang tidak beres. Coba ulangi beberapa saat lagi.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    companion object {
        const val LIST_TAHLIL = "LIST_TAHLIL"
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
