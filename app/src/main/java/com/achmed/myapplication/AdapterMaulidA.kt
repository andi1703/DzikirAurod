package com.achmed.myapplication

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.list_item_maulid_a.view.*

class AdapterMaulidA(
    private val context: Context?,
    private val modelMaulidA: List<ModelMaulidA>) :
    RecyclerView.Adapter<AdapterMaulidA.ViewHolder>()   {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterMaulidA.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_maulid_a, parent, false)
        return AdapterMaulidA.ViewHolder(view)
    }

    override fun onBindViewHolder(holder: AdapterMaulidA.ViewHolder, position: Int) {
        val data = modelMaulidA[position]

        holder.tvId.text = data.strId
        holder.tvName.text = data.strName
        holder.cvMaulidA.setOnClickListener{
            val intent = Intent(context, ActivityMaulidB::class.java)
            intent.putExtra(ActivityMaulidB.LIST_MAULID, modelMaulidA[position])
            context?.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return modelMaulidA.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var cvMaulidA: CardView
        var tvId: TextView
        var tvName: TextView

        init{
            cvMaulidA = itemView.cvMaulidA
            tvId = itemView.tvIdMaulidA
            tvName = itemView.tvMaulidA
        }
    }
}