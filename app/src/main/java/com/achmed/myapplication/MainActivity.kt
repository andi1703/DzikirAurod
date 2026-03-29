package com.achmed.myapplication

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.view.View
import android.view.WindowManager
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager.widget.ViewPager
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import kotlinx.android.synthetic.main.activity_main.*
import java.lang.Math.abs

class MainActivity : Activity(), View.OnClickListener {

    // on below line we are creating variable for view pager,
    // viewpager adapter and the image list.
    lateinit var viewPager: ViewPager
    lateinit var adapterViewPager: AdapterViewPager
    lateinit var imageList: List<Int>

    private lateinit var viewPager2: ViewPager2
    private val sliderHandler = Handler()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //viewpager2
        viewPager2 = findViewById(R.id.IklanKajian)

        val sliderItems: MutableList<SliderItem> = ArrayList()
        sliderItems.add(SliderItem(R.drawable.jimat))
        sliderItems.add(SliderItem(R.drawable.fiqih))
        sliderItems.add(SliderItem(R.drawable.tahsin))
        sliderItems.add(SliderItem(R.drawable.pembangunan))

        viewPager2.adapter = AdapterSlider(sliderItems, viewPager2)
        viewPager2.clipToPadding = false
        viewPager2.clipChildren = false
        viewPager2.offscreenPageLimit = 3
        viewPager2.getChildAt(0).overScrollMode = RecyclerView.OVER_SCROLL_NEVER

        val compositePageTransformer = CompositePageTransformer()
        compositePageTransformer.addTransformer(MarginPageTransformer(30))
        compositePageTransformer.addTransformer{page, position ->
            val r = 1 - abs(position)
            page.scaleY = 0.85f + r * 0.25f
        }

        viewPager2.setPageTransformer(compositePageTransformer)

        viewPager2.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback(){
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                sliderHandler.removeCallbacks(sliderRunnable)
                sliderHandler.postDelayed(sliderRunnable,8000)
            }
        })
            /*
        // initializing variables
        // of below line with their id.
        viewPager = findViewById(R.id.idViewPager)

        // on below line we are initializing
        // our image list and adding data to it.
        imageList = ArrayList<Int>()
        imageList = imageList + R.drawable.jimat
        imageList = imageList + R.drawable.info
        imageList = imageList + R.drawable.wirid
        imageList = imageList + R.drawable.tahlil
        imageList = imageList + R.drawable.sayyid

        // on below line we are initializing our view
        // pager adapter and adding image list to it.
        adapterViewPager = AdapterViewPager(this@MainActivity, imageList)

        // on below line we are setting
        // adapter to our view pager.
        viewPager.adapter = adapterViewPager

             */

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
                    View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        }

        if (Build.VERSION.SDK_INT >= 21) {
            setWindowFlag(this, WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, false)
            window.statusBarColor = Color.TRANSPARENT
        }

        relatifDzikir.setOnClickListener(this)
        relatifRotib.setOnClickListener(this)
        relatifTahlil.setOnClickListener(this)
        relatifkhawajagan.setOnClickListener(this)
        relatifBurdah.setOnClickListener(this)
        relatifMaulid.setOnClickListener(this)
        relatifManaqib.setOnClickListener(this)
        relatifTasbih.setOnClickListener(this)

    }

    private val sliderRunnable = Runnable {
        viewPager2.currentItem = viewPager2.currentItem + 1
    }

    override fun onPause() {
        super.onPause()
        sliderHandler.postDelayed(sliderRunnable, 3000)
    }

    override fun onResume() {
        super.onResume()
        sliderHandler.postDelayed(sliderRunnable, 3000)
    }


    override fun onClick(view: View) {
        when (view.id) {
            R.id.relatifDzikir -> {
                val intentDzikir = Intent(this@MainActivity, ActivityDzikirSholat::class.java)
                startActivity(intentDzikir)
            }
            R.id.relatifRotib -> {
                val intentRotib = Intent(this@MainActivity, ActivityRotib::class.java)
                startActivity(intentRotib)
            }
            R.id.relatifTahlil -> {
                val intentTahlil = Intent(this@MainActivity, ActivityTahlilA::class.java)
                startActivity(intentTahlil)
            }
            R.id.relatifkhawajagan -> {
                val intentKhawajagan = Intent(this@MainActivity, ActivityKhotm::class.java)
                startActivity(intentKhawajagan)
            }
            R.id.relatifBurdah -> {
                val intentBurdah = Intent(this@MainActivity, ActivityBabBurdah::class.java)
                startActivity(intentBurdah)
            }
            R.id.relatifMaulid -> {
                val intentMaulid = Intent(this@MainActivity, ActivityMaulidA::class.java)
                startActivity(intentMaulid)
            }
            R.id.relatifManaqib -> {
                val intentManaqib = Intent(this@MainActivity, ActivityManaqibA::class.java)
                startActivity(intentManaqib)
            }
            R.id.relatifTasbih -> {
                val intentTasbih = Intent(this@MainActivity, ActivityTasbeh::class.java)
                startActivity(intentTasbih)
            }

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
}