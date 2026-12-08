package it.etg.pmpm.practicagundam

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import it.etg.pmpm.practicagundam.databinding.ItemGunplaBinding


class GunplaAdapter(
    private val gunplas: List<Gunpla>,
    private val alPulsar: (Gunpla) -> Unit
) : RecyclerView.Adapter<GunplaAdapter.GunplaViewHolder>() {

    class GunplaViewHolder(val binding: ItemGunplaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GunplaViewHolder {
        val binding = ItemGunplaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return GunplaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GunplaViewHolder, position: Int) {
        val gunpla = gunplas[position]
        holder.binding.txModelo.text = gunpla.modelo
        holder.binding.txSerie.text =gunpla.serie

        holder.binding.root.setOnClickListener { alPulsar(gunpla) }
    }

    override fun getItemCount() = gunplas.size
}