package com.achmed.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.list_item_maulid_b.view.*

class AdapterMaulidB (
    private val context: Context?,
    private val modelMaulidB: List<ModelMaulidB>) :
    RecyclerView.Adapter<AdapterMaulidB.ViewHolder>()   {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterMaulidB.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_maulid_b, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: AdapterMaulidB.ViewHolder, position: Int) {
        if(position % 2 ==0) {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.white));
        } else {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.putih_tulang));
        }

        val data = modelMaulidB [position]

        holder.tvIdMaulidB.text = data.strId
        holder.tvArabMaulidB.text = data.strArab
    }

    override fun getItemCount(): Int {
        return modelMaulidB.size
    }

    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        var tvIdMaulidB: TextView
        var tvArabMaulidB: TextView

        init {
            tvIdMaulidB = itemView.tvIdMaulidB
            tvArabMaulidB = itemView.tvMaulidB
        }
    }

}