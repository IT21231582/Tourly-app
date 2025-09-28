package com.example.tourly.ui.doctors

import android.view.*
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.tourly.R
import com.example.tourly.models.Doctor

class DoctorsAdapter(
    private var items: List<Doctor>,
    private val onClick: (Doctor) -> Unit
) : RecyclerView.Adapter<DoctorsAdapter.VH>() {
    
    fun submit(list: List<Doctor>) { 
        items = list
        notifyDataSetChanged() 
    }
    
    override fun onCreateViewHolder(p: ViewGroup, vt: Int) = 
        VH(LayoutInflater.from(p.context).inflate(R.layout.item_doctor_card, p, false))
    
    override fun onBindViewHolder(h: VH, i: Int) = h.bind(items[i], onClick)
    
    override fun getItemCount() = items.size
    
    class VH(v: View): RecyclerView.ViewHolder(v) {
        private val img: ImageView = v.findViewById(R.id.imgDoctor)
        private val name: TextView = v.findViewById(R.id.tvName)
        private val spec: TextView = v.findViewById(R.id.tvSpec)
        
        fun bind(d: Doctor, onClick: (Doctor) -> Unit) {
            img.setImageResource(d.photoRes)
            name.text = d.name
            spec.text = d.specialty
            itemView.setOnClickListener { onClick(d) }
        }
    }
}