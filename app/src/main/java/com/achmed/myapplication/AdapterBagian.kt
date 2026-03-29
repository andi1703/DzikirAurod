package com.achmed.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.list_item_bagian.view.*

class AdapterBagian (
    private val context: Context?,
    private val modelBagian: List<ModelBagian>
    ): RecyclerView.Adapter<AdapterBagian.ViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterBagian.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_bagian, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: AdapterBagian.ViewHolder, position: Int) {
        if(position % 2 ==0) {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.white));
        } else {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.putih_tulang));
        }

        val data = modelBagian[position]

        holder.tvId.text = data.strId
        holder.tvArab.text = data.strArab
    }

    override fun getItemCount(): Int {
        return modelBagian.size
    }

    class ViewHolder (itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tvId: TextView
        var tvArab: TextView

        init {
            tvId = itemView.tv_Id
            tvArab = itemView.tv_Arab
        }
    }
}