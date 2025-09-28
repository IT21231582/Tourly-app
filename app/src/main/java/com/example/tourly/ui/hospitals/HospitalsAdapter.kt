package com.example.tourly.ui.hospitals

import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.example.tourly.R
import com.example.tourly.models.Hospital

class HospitalsAdapter(
    private var items: List<Hospital>,
    private val onCard: (Hospital) -> Unit,
    private val onCall: (Hospital) -> Unit,
    private val onReview: (Hospital) -> Unit
) : RecyclerView.Adapter<HospitalsAdapter.VH>() {

    fun submit(list: List<Hospital>) { 
        items = list
        notifyDataSetChanged() 
    }
    
    override fun onCreateViewHolder(p: ViewGroup, vt: Int) = 
        VH(LayoutInflater.from(p.context).inflate(R.layout.item_hospital_card, p, false))
    
    override fun onBindViewHolder(h: VH, i: Int) = h.bind(items[i], onCard, onCall, onReview)
    
    override fun getItemCount() = items.size

    class VH(v: View): RecyclerView.ViewHolder(v) {
        private val logo: ImageView = v.findViewById(R.id.imgLogo)
        private val name: TextView = v.findViewById(R.id.tvName)
        private val loc: TextView = v.findViewById(R.id.tvLocation)
        private val btnCall: Button = v.findViewById(R.id.btnCall)
        private val btnAdd: Button = v.findViewById(R.id.btnAddReview)
        
        fun bind(h: Hospital, onCard: (Hospital) -> Unit, onCall: (Hospital) -> Unit, onReview: (Hospital) -> Unit) {
            logo.setImageResource(h.logoRes)
            name.text = h.name
            loc.text = h.location
            itemView.setOnClickListener { onCard(h) }
            btnCall.setOnClickListener { onCall(h) }
            btnAdd.setOnClickListener { onReview(h) }
        }
    }
}