package com.example.foodorderapp.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.foodorderapp.databinding.ViewholderCategoryBinding
import com.example.foodorderapp.domain.Category

class CategoryAdapter(
    private val categoryList: ArrayList<Category>
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {
    lateinit var context: Context

    override fun getItemCount(): Int= categoryList.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        context = parent.context
        val binding = ViewholderCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categoryList.get(position)
        holder.binding.tvCategory.text = category.name

        var drawableRes = context.resources.getIdentifier(
            category.imagePath,
            "drawable",
            holder.binding.root.context.packageName
        )

        Glide.with(context).load(categoryList.get(position).imagePath).into(holder.binding.imgCategory)

    }

    inner class CategoryViewHolder(
        val binding: ViewholderCategoryBinding
    ) : RecyclerView.ViewHolder(binding.root)

}