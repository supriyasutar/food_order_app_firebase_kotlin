package com.example.foodorderapp

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.recyclerview.widget.GridLayoutManager
import com.example.foodorderapp.adapter.CategoryAdapter
import com.example.foodorderapp.databinding.ActivityMainBinding
import com.example.foodorderapp.domain.Category
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener

class MainActivity : BaseActivity() {

    lateinit var _binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(_binding.root)

        initCategory()
    }

    private fun initCategory() {
        var myRef = database.getReference("Category")
        //_binding.progressBarCategory.visibility = View.GONE
        val list = ArrayList<Category>()

        myRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if(snapshot.exists()){
                    for (issue in snapshot.children) {
                        issue.getValue(Category::class.java)?.let { list.add(it) }
                    }
                }

                if (list.size > 0) {
                    _binding.rvCategoryList.layoutManager = GridLayoutManager(this@MainActivity,3 )
                    _binding.rvCategoryList.adapter = CategoryAdapter(list)
                }
                //_binding.progressBarCategory.visibility = View.GONE
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }
        })
    }
}