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
import kotlinx.android.synthetic.main.list_item_burdah.view.*

class AdapterBabBurdah(
    private val context: Context?,
    private val modelBabBurdah: List<ModelBabBurdah>) :
    RecyclerView.Adapter<AdapterBabBurdah.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterBabBurdah.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_burdah, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: AdapterBabBurdah.ViewHolder, position: Int) {
        val data = modelBabBurdah[position]

        holder.tvId.text = data.strId
        holder.tvName.text = data.strName
        holder.tvPasal.text = data.strPasal
        holder.tvTentang.text = data.strTentang
        holder.cvBurdah.setOnClickListener{
            val intent = Intent(context, ActivitySyairBurdah::class.java)
            intent.putExtra(ActivitySyairBurdah.LIST_BAB, modelBabBurdah[position])
            context?.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return modelBabBurdah.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)  {
        var cvBurdah: CardView
        var tvId: TextView
        var tvName: TextView
        var tvPasal: TextView
        var tvTentang: TextView

        init {
            cvBurdah = itemView.cvBurdah
            tvId = itemView.tvId
            tvName = itemView.tvName
            tvPasal = itemView.tvPasal
            tvTentang = itemView.tvTentang
        }
    }
}