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
import kotlinx.android.synthetic.main.activity_bagian.*
import kotlinx.android.synthetic.main.list_item_rotib.*
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.nio.charset.StandardCharsets

class ActivityBagian : AppCompatActivity() {

    lateinit var adapterBagian: AdapterBagian
    lateinit var modelRotib: ModelRotib
    var modelBagian: MutableList<ModelBagian> = ArrayList()
    var strName: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bagian)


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
        modelRotib = intent.getSerializableExtra(LIST_BAGIAN) as ModelRotib
        if (modelRotib != null) {
            strName = modelRotib.strName

            tvBagian.setText(strName)

            //set data adapter to recyclerview
            adapterBagian = AdapterBagian(this, modelBagian)

            if (this.resources.configuration.orientation == Configuration.ORIENTATION_PORTRAIT) {
                rvBagian.setLayoutManager(GridLayoutManager(this, 1))
            } else {
                rvBagian.setLayoutManager(GridLayoutManager(this, 1))
            }

            rvBagian.setAdapter(adapterBagian)
            rvBagian.setHasFixedSize(true)

            //method untuk menampilkan data bagian rotib
            getBagian()

        }

        setSupportActionBar(toolbar)
        assert(supportActionBar != null)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)


    }

    private fun getBagian() {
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
                    val jsonObjectData = jsonArray.getJSONObject(i)
                    if (jsonObjectData.getString("name") == strName) {
                        val jsonArraySyair = jsonObjectData.getJSONArray("isirotib")
                        for (j in 0 until jsonArraySyair.length()) {
                            val dataApi = ModelBagian()
                            val objectSyair = jsonArraySyair.getJSONObject(j)
                            dataApi.strId = objectSyair.getString("id")
                            dataApi.strArab = objectSyair.getString("arab")
                            modelBagian.add(dataApi)
                        }
                    }
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
        } catch (ignored: IOException) {
            Toast.makeText(
                this@ActivityBagian, "Oops, ada yang tidak beres. Coba ulangi beberapa saat lagi.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    companion object {
        const val LIST_BAGIAN = "LIST_BAGIAN"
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
