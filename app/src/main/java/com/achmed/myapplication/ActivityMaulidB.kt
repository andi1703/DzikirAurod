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
import kotlinx.android.synthetic.main.activity_maulid_a.*
import kotlinx.android.synthetic.main.activity_maulid_b.*
import kotlinx.android.synthetic.main.activity_syair_burdah.*
import kotlinx.android.synthetic.main.activity_syair_burdah.toolbar
import kotlinx.android.synthetic.main.activity_tahlil_b.*
import kotlinx.android.synthetic.main.list_item_maulid_a.*
import kotlinx.android.synthetic.main.list_item_maulid_b.*
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.nio.charset.StandardCharsets

class ActivityMaulidB : AppCompatActivity() {

    lateinit var adapterMaulidB: AdapterMaulidB
    lateinit var modelMaulidA: ModelMaulidA
    var modelMaulidB: MutableList<ModelMaulidB> = ArrayList()
    var strName: String? = null
    var strDoa: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_maulid_b)

        // set transparent statusbar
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
        modelMaulidA = intent.getSerializableExtra(ActivityMaulidB.LIST_MAULID) as ModelMaulidA
        if (modelMaulidA != null) {
            strName = modelMaulidA.strName
            strDoa = modelMaulidA.strDoa

            tvPasalMaulid.setText(strName)
            tvDoa.setText(strDoa)

            //set data adapter to recyclerview
            adapterMaulidB = AdapterMaulidB(this, modelMaulidB)

            if (this.resources.configuration.orientation == Configuration.ORIENTATION_PORTRAIT) {
                rvMaulidB.setLayoutManager(GridLayoutManager(this, 1))
            } else {
                rvMaulidB.setLayoutManager(GridLayoutManager(this, 1))
            }

            rvMaulidB.setAdapter(adapterMaulidB)
            rvMaulidB.setHasFixedSize(true)

            setSupportActionBar(toolbar)
            assert(supportActionBar != null)
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
            supportActionBar?.setDisplayShowTitleEnabled(false)

            getListMaulidB()

        }
    }


    private fun getListMaulidB() {
        try {
            val stream = assets.open("simtudduror.json")
            val size = stream.available()
            val buffer = ByteArray(size)
            stream.read(buffer)
            stream.close()
            val strContent = String(buffer, StandardCharsets.UTF_8)
            try {
                val jsonObject = JSONObject(strContent)
                val jsonArray = jsonObject.getJSONArray("datamaulid")
                for (i in 0 until jsonArray.length()) {
                    val jsonObjectData = jsonArray.getJSONObject(i)
                    if (jsonObjectData.getString("name") == strName) {
                        val jsonArrayMaulidB = jsonObjectData.getJSONArray("pasal")
                        for (j in 0 until jsonArrayMaulidB.length()) {
                            val dataApi = ModelMaulidB()
                            val objectMaulidB = jsonArrayMaulidB.getJSONObject(j)
                            dataApi.strId = objectMaulidB.getString("id")
                            dataApi.strArab = objectMaulidB.getString("arab")
                            modelMaulidB.add(dataApi)
                        }
                    }
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        } catch (ignored: IOException) {
            Toast.makeText(
                this@ActivityMaulidB, "Oops, ada yang tidak beres. Coba ulangi beberapa saat lagi.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    companion object {
        const val LIST_MAULID = "LIST_MAULID"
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

