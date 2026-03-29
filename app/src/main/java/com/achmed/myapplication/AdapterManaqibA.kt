package com.achmed.myapplication

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.achmed.burdah26.model.ModelBabBurdah
import com.achmed.myapplication.ActivitySyairBurdah.Companion.LIST_BAB
import kotlinx.android.synthetic.main.list_item_manaqib_a.view.*

class AdapterManaqibA(
    private val context: Context?,
    private val modelManaqibA: List<ModelManaqibA>) :
    RecyclerView.Adapter<AdapterManaqibA.ViewHolder>()  {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterManaqibA.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_manaqib_a, parent, false)
        return AdapterManaqibA.ViewHolder(view)
    }

    override fun onBindViewHolder(holder: AdapterManaqibA.ViewHolder, position: Int) {
       val data = modelManaqibA[position]

        holder.tvId.text = data.strId
        holder.tvName.text = data.strName
        holder.cvManaqibA.setOnClickListener{
            val intent = Intent(context, ActivityManaqibB::class.java)
            intent.putExtra(ActivityManaqibB.LIST_BAB, modelManaqibA[position])
            context?.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return modelManaqibA.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)  {
        var cvManaqibA: CardView
        var tvId: TextView
        var tvName: TextView

        init {
            cvManaqibA = itemView.cvManaqibA
            tvId = itemView.tvIdManaqibA
            tvName = itemView.tvNameManaqibA
        }
    }
}