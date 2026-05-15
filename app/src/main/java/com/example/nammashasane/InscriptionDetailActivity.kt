package com.example.nammashasane

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class InscriptionDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inscription_detail)

        val title = intent.getStringExtra("title")
        val story = intent.getStringExtra("story")
        val kannada = intent.getStringExtra("kannada")
        val district = intent.getStringExtra("district")
        val period = intent.getStringExtra("period")

        findViewById<TextView>(R.id.detailTitle).text = title
        findViewById<TextView>(R.id.detailStory).text = story
        findViewById<TextView>(R.id.detailKannada).text = kannada
        findViewById<TextView>(R.id.detailDistrict).text = district
        findViewById<TextView>(R.id.detailTimePeriod).text = period
    }
}