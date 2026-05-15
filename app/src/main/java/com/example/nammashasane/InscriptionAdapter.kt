package com.example.nammashasane

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class InscriptionAdapter(
    private var inscriptions: List<InscriptionEntity>,
    private val onItemClick: (InscriptionEntity) -> Unit
) : RecyclerView.Adapter<InscriptionAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.itemTitle)
        val district: TextView = view.findViewById(R.id.itemDistrict)
        val timePeriod: TextView = view.findViewById(R.id.itemTimePeriod)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_inscription, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val inscription = inscriptions[position]
        holder.title.text = inscription.title
        holder.district.text = "District: ${inscription.district}"
        holder.timePeriod.text = "Period: ${inscription.timePeriod}"

        holder.itemView.setOnClickListener {
            onItemClick(inscription)
        }
    }

    override fun getItemCount() = inscriptions.size

    fun updateData(newList: List<InscriptionEntity>) {
        inscriptions = newList
        notifyDataSetChanged()
    }
}