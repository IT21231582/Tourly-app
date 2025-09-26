package com.example.tourly.ui.hospitals

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.tourly.R
import com.example.tourly.models.Hospital

class HospitalsAdapter(
    private var items: List<Hospital>,
    private val onCardClick: (Hospital) -> Unit,
    private val onCall: (Hospital) -> Unit,
    private val onAddReview: (Hospital) -> Unit
) : RecyclerView.Adapter<HospitalsAdapter.VH>() {

    fun submit(list: List<Hospital>) { items = list; notifyDataSetChanged() }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_hospital_card, parent, false)
        return VH(v)
    }
    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(items[position], onCardClick, onCall, onAddReview)
    override fun getItemCount() = items.size

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        private val logo: ImageView = v.findViewById(R.id.imgLogo)
        private val name: TextView = v.findViewById(R.id.tvName)
        private val loc: TextView = v.findViewById(R.id.tvLocation)
        private val rating: TextView = v.findViewById(R.id.tvRating)
        private val likes: TextView = v.findViewById(R.id.tvLikes)
        private val btnCall: Button = v.findViewById(R.id.btnCall)
        private val btnAdd: Button = v.findViewById(R.id.btnAddReview)

        fun bind(h: Hospital, onCardClick: (Hospital)->Unit, onCall: (Hospital)->Unit, onAddReview: (Hospital)->Unit) {
            logo.setImageResource(h.logoRes)
            name.text = h.name
            loc.text = h.location
            rating.text = h.rating.toString()
            likes.text = h.likes.toString()

            itemView.setOnClickListener { onCardClick(h) }
            btnCall.setOnClickListener { onCall(h) }
            btnAdd.setOnClickListener { onAddReview(h) }
        }
    }
}
