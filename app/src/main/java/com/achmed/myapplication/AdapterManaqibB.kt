package com.achmed.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.activity_manaqib_b.view.*
import kotlinx.android.synthetic.main.list_item_manaqib_b.view.*
import kotlinx.android.synthetic.main.list_item_syair.view.*

class AdapterManaqibB(
    private val context: Context?,
    private val modelManaqibB: List<ModelManaqibB>) :
    RecyclerView.Adapter<AdapterManaqibB.ViewHolder>()  {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterManaqibB.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_manaqib_b, parent, false)
        return AdapterManaqibB.ViewHolder(view)
    }

    override fun onBindViewHolder(holder: AdapterManaqibB.ViewHolder, position: Int) {
        if(position % 2 ==0) {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.white));
        } else {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.putih_tulang));
        }

        val data = modelManaqibB[position]
        holder.tvId.text = data.strId
        holder.tvArab.text = data.strArab
    }

    override fun getItemCount(): Int {
        return modelManaqibB.size
    }

    open class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tvId: TextView
        var tvArab: TextView

        init {
            tvId = itemView.tv_IdPasalManaqibB
            tvArab = itemView.tv_ArabManaqibB
        }
    }
}