package com.bwx1y.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.bwx1y.myapplication.databinding.ActivityMainBinding
import com.bwx1y.myapplication.databinding.CategoryLayoutBinding
import com.bwx1y.myapplication.databinding.LayoutBookDataBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import org.json.JSONArray
import java.net.URL

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    var filter = JSONArray("[]")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        GlobalScope.launch(Dispatchers.IO) {
            val conn = URL("http://10.0.2.2:5000/Api/Book").openStream().bufferedReader().readText()
            val data = JSONArray(conn)

            runOnUiThread {
                binding.dataBook.adapter = object : RecyclerView.Adapter<HolderBook>() {
                    override fun onCreateViewHolder(
                        parent: ViewGroup,
                        viewType: Int
                    ): HolderBook {
                        return HolderBook(LayoutBookDataBinding.inflate(LayoutInflater.from(parent.context), parent, false))
                    }

                    override fun getItemCount(): Int {
                        return filter.length()
                    }

                    override fun onBindViewHolder(holder: HolderBook, position: Int) {
                        holder.binding.tile.text = filter.getJSONObject(position).getString("name")
                        holder.binding.author.text = filter.getJSONObject(position).getString("authors")
                    }
                }

                binding.categoryRc.adapter = object : RecyclerView.Adapter<HolderCategory>() {
                    override fun onCreateViewHolder(
                        parent: ViewGroup,
                        viewType: Int
                    ): HolderCategory {
                        return HolderCategory(CategoryLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false))
                    }

                    override fun getItemCount(): Int {
                        return data.length()
                    }

                    override fun onBindViewHolder(holder: HolderCategory, position: Int) {
                        val item = data.getJSONObject(position)

                        holder.binding.categortyTitle.text = item.getString("name")

                        holder.binding.categortyTitle.setOnClickListener {
                            filter = item.getJSONArray("books")

                            Toast.makeText(holder.itemView.context, "${filter.length()}", Toast.LENGTH_SHORT).show()
                            (binding.dataBook.adapter as RecyclerView.Adapter<HolderBook>).notifyDataSetChanged()
                        }
                    }
                }
            }
        }
    }

    class HolderBook(val binding: LayoutBookDataBinding) : RecyclerView.ViewHolder(binding.root)
    class HolderCategory(val binding: CategoryLayoutBinding) : RecyclerView.ViewHolder(binding.root)
}