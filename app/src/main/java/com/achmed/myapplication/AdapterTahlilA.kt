package com.achmed.myapplication

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.list_item_tahlila.view.*

class AdapterTahlilA (
    private val context: Context?,
    private val modelTahlilA: List<ModelTahlilA> ):
    RecyclerView.Adapter<AdapterTahlilA.ViewHolder>()    {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterTahlilA.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_tahlila, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: AdapterTahlilA.ViewHolder, position: Int) {
        val data = modelTahlilA[position]

        holder.tvIdTahlilA.text = data.strId
        holder.tvTahlilA.text = data.strName
        holder.cvTahlilA.setOnClickListener{
            val intent = Intent(context, ActivityTahlilB::class.java)
            intent.putExtra(ActivityTahlilB.LIST_TAHLIL, modelTahlilA[position])
            context?.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return modelTahlilA.size
    }

    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        var cvTahlilA: CardView
        var tvIdTahlilA: TextView
        var tvTahlilA: TextView

        init {
            cvTahlilA = itemView.cvBurdah
            tvIdTahlilA = itemView.tvIdTahlilA
            tvTahlilA = itemView.tvNameTahlilA
        }
    }
}