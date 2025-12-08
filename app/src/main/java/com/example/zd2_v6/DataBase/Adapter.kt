package com.example.zd2_v6.DataBase
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.zd2_v6.R

class Adapter : RecyclerView.Adapter<Adapter.PracticeViewHolder>() {
    private var practices = emptyList<Practice>()

    class PracticeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val samo: TextView = itemView.findViewById(R.id.text_samo)
        val relax: TextView = itemView.findViewById(R.id.text_relax)
        val category: TextView = itemView.findViewById(R.id.textCategory)
        val mood: TextView = itemView.findViewById(R.id.textMood)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PracticeViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item, parent, false)
        return PracticeViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: PracticeViewHolder, position: Int) {
        val current = practices[position]
        holder.samo.text = current.samo
        holder.relax.text = current.relax
        holder.category.text = "Категория: ${current.category}"
        holder.mood.text = "Оценка: ${current.mood}"
    }

    override fun getItemCount() = practices.size

    fun updateList(newList: List<Practice>) {
        practices = newList
        notifyDataSetChanged()
    }
}