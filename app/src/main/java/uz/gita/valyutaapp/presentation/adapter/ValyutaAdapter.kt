package uz.gita.valyutaapp.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import uz.gita.valyutaapp.R
import uz.gita.valyutaapp.data.model.ValyutaUiData
import uz.gita.valyutaapp.databinding.ItemValyutaBinding

class ValyutaAdapter(private val onItemClick: (ValyutaUiData) -> Unit) : ListAdapter<ValyutaUiData, ValyutaAdapter.ValyutaViewHolder>(DiffCallback) {


    object DiffCallback : DiffUtil.ItemCallback<ValyutaUiData>() {
        override fun areItemsTheSame(oldItem: ValyutaUiData, newItem: ValyutaUiData): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: ValyutaUiData, newItem: ValyutaUiData): Boolean =
            oldItem == newItem
    }




    inner class ValyutaViewHolder(
        private val binding: ItemValyutaBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ValyutaUiData) = with(binding) {
            Glide.with(imageFlag.context)
                .load(item.flagUrl)
                .placeholder(R.drawable.img_1)
                .circleCrop()
                .into(imageFlag)

            txtValyutaType.text = item.ccy
            txtValyutaInfo.text = item.ccyNmUz

            val rateText = if (item.nominal != "1") {
                "${item.nominal} ${item.ccy} = ${item.rate} UZS"
            } else {
                "${item.rate} UZS"
            }
            textValyutaToUz.text = rateText

            val diffValue = item.diff.toDoubleOrNull() ?: 0.0
            textValyutaProcent.text = "${item.diff}%"



            if (diffValue < 0.1) {
                iconStatus.setImageResource(R.drawable.ic_arrow_down_red)
            } else {
                iconStatus.setImageResource(R.drawable.ic_arrow_up_green)
            }

            root.setOnClickListener {
                onItemClick(item)
            }
        }
    }











    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ValyutaViewHolder {
        val binding = ItemValyutaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ValyutaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ValyutaViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}