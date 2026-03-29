package com.achmed.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.list_item_tahlil_b.view.*

class AdapterTahlilB(
    private val context: Context?,
    private val modelTahlilB: List<ModelTahlilB> ):
RecyclerView.Adapter<AdapterTahlilB.ViewHolder>()    {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterTahlilB.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_tahlil_b, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: AdapterTahlilB.ViewHolder, position: Int) {
        if(position % 2 ==0) {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.white));
        } else {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.putih_tulang));
        }

        val data = modelTahlilB[position]

        holder.tvIdTahlilB.text = data.strIdTahlilB
        holder.tvArabTahlilB.text = data.strArabTahlilB
    }

    override fun getItemCount(): Int {
        return  modelTahlilB.size
    }

    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        var tvIdTahlilB: TextView
        var tvArabTahlilB: TextView

        init {
            tvIdTahlilB = itemView.tv_IdTahlilB
            tvArabTahlilB = itemView.tv_ArabTahlilB
        }
    }
}