package com.achmed.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.list_item_dzikirsholat.view.*

class AdapterDzikirSholat(
        private val context: Context?,
        private val modelDzikirSholat: List<ModelDzikirSholat>) :
        RecyclerView.Adapter<AdapterDzikirSholat.ViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AdapterDzikirSholat.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_dzikirsholat,parent, false)
        return  ViewHolder(view)
    }

    override fun onBindViewHolder(holder: AdapterDzikirSholat.ViewHolder, position: Int) {

        if(position % 2 ==0) {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.white));
        } else {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.putih_tulang));
        }

        val data = modelDzikirSholat[position]

        holder.tvId.text = data.strIdDzikir
        holder.tvArab.text = data.strArabDzikir
    }

    override fun getItemCount(): Int {
        return modelDzikirSholat.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        var tvId: TextView
        var tvArab: TextView

        init {
            tvId = itemView.tv_IdDzikir
            tvArab = itemView.tv_ArabDzikir
        }
    }

}
