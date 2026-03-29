package com.achmed.myapplication

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import kotlinx.android.synthetic.main.list_item_rotib.view.*

class AdapterRotib(
    private val context: Context?,
    private val modelRotib: List<ModelRotib>
    ): RecyclerView.Adapter<AdapterRotib.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AdapterRotib.ViewHolder {
       val view = LayoutInflater.from(parent.context).inflate(R.layout.list_item_rotib, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: AdapterRotib.ViewHolder, position: Int) {
       val data = modelRotib[position]

        holder.tvId.text = data.strId
        holder.tvName.text = data.strName
        holder.cvBurdah.setOnClickListener {
        val intent = Intent(context, ActivityBagian::class.java)
            intent.putExtra(ActivityBagian.LIST_BAGIAN, modelRotib[position])
            context?.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return modelRotib.size
    }

    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        var cvBurdah: CardView
        var tvId: TextView
        var tvName: TextView

        init{
            cvBurdah = itemView.cvBurdah
            tvId = itemView.tvId
            tvName = itemView.tvName
        }
    }
}