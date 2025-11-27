package com.example.realtime_pose_detection

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.realtime_pose_detection.Model.ExerciseDataModel

class HomeScreen : AppCompatActivity() {

    private  lateinit var exerciseListView:ListView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        exerciseListView = findViewById(R.id.exerciseList)

        var list = listOf(
            ExerciseDataModel("Push Ups",R.drawable.pushup,1, Color.parseColor("#0041a8")),
            ExerciseDataModel("Squats",R.drawable.squat,2, Color.parseColor("#f20226")),
            ExerciseDataModel("Jumping Jacks",R.drawable.jumping,3, Color.parseColor("#f7680f")),
            ExerciseDataModel("Plank To Downward Dog",R.drawable.plank,4, Color.parseColor("#008a40")),
        )

        var adapter = ExerciseAdapter(this,list)
        exerciseListView.adapter = adapter
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.about_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_about -> {
                val intent = Intent(this, AboutActivity::class.java)
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
    class ExerciseAdapter(val context:Context,val excerciseList:List<ExerciseDataModel>):BaseAdapter(){
        override fun getCount(): Int {
            return excerciseList.size;
        }

        override fun getItem(position: Int): Any {
            return excerciseList[position]
        }

        override fun getItemId(position: Int): Long {
            return position.toLong()
        }

        override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
              var view = LayoutInflater.from(context).inflate(R.layout.exercise_item,parent,false)
              var titleTV = view.findViewById<TextView>(R.id.textView3)
              var exerciseImg = view.findViewById<ImageView>(R.id.imageView)
               var card = view.findViewById<CardView>(R.id.cardView)

            card.setOnClickListener {
                var intent = Intent(context,MainActivity::class.java)
                intent.putExtra("data",excerciseList[position])
                context.startActivity(intent)
            }

              card.setCardBackgroundColor(excerciseList[position].color)
              Glide.with(context).asGif().load(excerciseList[position].image).into(exerciseImg)
              titleTV.setText(excerciseList[position].title)
            return view;
        }

    }

}