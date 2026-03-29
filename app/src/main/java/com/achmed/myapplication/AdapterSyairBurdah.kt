package com.achmed.myapplication

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.achmed.burdah26.model.ModelSyairBurdah
import kotlinx.android.synthetic.main.list_item_syair.view.*

class AdapterSyairBurdah(
    private val context: Context?,
    private val modelSyairBurdah: List<ModelSyairBurdah>) :
    RecyclerView.Adapter<AdapterSyairBurdah.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterSyairBurdah.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_syair, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: AdapterSyairBurdah.ViewHolder, position: Int) {
        if(position % 2 ==0) {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.white));
        } else {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.getContext(), R.color.putih_tulang));
        }

        val data = modelSyairBurdah[position]

        holder.tvId.text = data.strId
        holder.tvArab.text = data.strArab
        holder.tvLatin.text = data.strLatin
        holder.tvArti.text = data.strArti
    }

    override fun getItemCount(): Int {
        return modelSyairBurdah.size
    }

    open class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tvId: TextView
        var tvArab: TextView
        var tvLatin: TextView
        var tvArti: TextView

        init {
            tvId = itemView.tv_Id
            tvArab = itemView.tv_Arab
            tvLatin = itemView.tv_Latin
            tvArti = itemView.tv_Terjemah
        }
    }
}