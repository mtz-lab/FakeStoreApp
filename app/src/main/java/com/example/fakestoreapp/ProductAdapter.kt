package com.example.fakestoreapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class ProductAdapter(private val products: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    // 1. ViewHolder: Conecta el código con los IDs del XML (incluyendo los nuevos)
    class ProductViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val productImage: ImageView = view.findViewById(R.id.productImage)
        val productTitle: TextView = view.findViewById(R.id.productTitle)
        val productPrice: TextView = view.findViewById(R.id.productPrice)
        val productCategory: TextView = view.findViewById(R.id.productCategory)
        val productDescription: TextView = view.findViewById(R.id.productDescription)
        val productRating: TextView = view.findViewById(R.id.productRating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        // Inflamos el diseño de la tarjeta
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]

        // 2. Asignamos los valores básicos
        holder.productTitle.text = product.title
        holder.productCategory.text = product.category.uppercase() // Un toque de diseño

        // Formato de precio con dos decimales
        holder.productPrice.text = String.format("$%.2f", product.price)

        // 3. Asignamos las propiedades adicionales (Tarea completa)
        holder.productDescription.text = product.description

        // Accedemos al objeto anidado 'rating'
        val ratingText = "⭐ ${product.rating.rate} (${product.rating.count} reviews)"
        holder.productRating.text = ratingText

        // 4. Carga de imagen con Glide
        Glide.with(holder.itemView.context)
            .load(product.image)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.stat_notify_error)
            .into(holder.productImage)
    }

    override fun getItemCount(): Int = products.size
}