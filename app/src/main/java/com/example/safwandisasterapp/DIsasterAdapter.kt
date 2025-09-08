package com.example.safwandisasterapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.safwandisasterapp.databinding.ItemDisasterBinding

typealias OnClickDisaster = (Disaster) -> Unit

class DisasterAdapter(
    private val listDisaster: List<Disaster>,
    private val onClickDisaster: OnClickDisaster
) : RecyclerView.Adapter<DisasterAdapter.ItemDisasterViewHolder>() {

    inner class ItemDisasterViewHolder(
        private val binding: ItemDisasterBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(data: Disaster) = with(binding) {
            txtDisasterName.text = data.nameDisaster
            txtLocation.text = data.location ?: "—"
            chipType.text = data.disasterType

            // Icon yang lebih beragam berdasarkan jenis bencana
            imgIcon.setImageResource(
                when (data.disasterType.lowercase()) {
                    "alam" -> when (data.nameDisaster.lowercase()) {
                        "gempa bumi" -> android.R.drawable.ic_menu_rotate
                        "tsunami" -> android.R.drawable.ic_menu_today
                        "gunung meletus" -> android.R.drawable.ic_menu_upload
                        "banjir" -> android.R.drawable.ic_menu_view
                        "kebakaran hutan" -> android.R.drawable.ic_notification_overlay
                        "tanah longsor" -> android.R.drawable.ic_menu_slideshow
                        "kekeringan" -> android.R.drawable.ic_menu_day
                        "badai" -> android.R.drawable.ic_menu_compass
                        else -> android.R.drawable.ic_menu_compass
                    }
                    "buatan manusia" -> when (data.nameDisaster.lowercase()) {
                        "kecelakaan industri" -> android.R.drawable.ic_menu_manage
                        "serangan siber" -> android.R.drawable.ic_menu_info_details
                        "konflik bersenjata" -> android.R.drawable.ic_menu_close_clear_cancel
                        "pencemaran lingkungan" -> android.R.drawable.ic_menu_delete
                        "kecelakaan transportasi" -> android.R.drawable.ic_menu_directions
                        else -> android.R.drawable.ic_dialog_alert
                    }
                    "biologis" -> android.R.drawable.ic_menu_help
                    "teknologi" -> android.R.drawable.ic_menu_preferences
                    else -> android.R.drawable.ic_dialog_info
                }
            )

            itemView.setOnClickListener { onClickDisaster(data) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemDisasterViewHolder {
        val binding = ItemDisasterBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ItemDisasterViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemDisasterViewHolder, position: Int) {
        holder.bind(listDisaster[position])
    }

    override fun getItemCount(): Int = listDisaster.size
}