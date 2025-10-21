package com.example.carapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.carapplication.databinding.ItemCarBinding

class CarAdapter(val listCar: List<CarModel>, val onClick:(CarModel)-> Unit): RecyclerView.Adapter<CarAdapter.CarViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CarViewHolder {
        return CarViewHolder(ItemCarBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(
        holder: CarViewHolder,
        position: Int
    ) {
        holder.onBind(listCar[position])

    }

    override fun getItemCount(): Int {
        return listCar.size
    }

    inner class CarViewHolder(private val binding: ItemCarBinding):
        RecyclerView.ViewHolder(binding.root){
        fun onBind(carModel: CarModel){
            binding.tvTitle.text = carModel.title
            binding.tvDesc.text = carModel.desc
            binding.tvStatus.text = carModel.stat
            Glide.with(binding.imgCar).load(carModel.Image).into(binding.imgCar)

            itemView.setOnClickListener {
                onClick(carModel)
                }
        }
    }
}