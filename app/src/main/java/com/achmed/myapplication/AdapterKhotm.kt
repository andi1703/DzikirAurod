package com.achmed.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.list_item_dzikirsholat.view.*
import kotlinx.android.synthetic.main.list_item_khotm.view.*

class AdapterKhotm(
    private val context: Context?,
    private val modelKhotm: List<ModelKhotm>) :
    RecyclerView.Adapter<AdapterKhotm.ViewHolder>()  {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterKhotm.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_khotm,parent, false)
        return AdapterKhotm.ViewHolder(view)
    }

    override fun onBindViewHolder(holder: AdapterKhotm.ViewHolder, position: Int) {
        if(position % 2 ==0) {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.white));
        } else {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.putih_tulang));
        }

        val data = modelKhotm[position]

        holder.tvId.text = data.strIdDzikir
        holder.tvArab.text = data.strArabDzikir
    }

    override fun getItemCount(): Int {
        return modelKhotm.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        var tvId: TextView
        var tvArab: TextView

        init {
            tvId = itemView.tv_IdKhotm
            tvArab = itemView.tv_ArabKhotm
        }
    }
}