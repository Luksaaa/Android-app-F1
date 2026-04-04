package com.example.f1

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Typeface
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    val SPLASH_SCREEN = 3000

    private lateinit var Formula_anim: Animation
    private lateinit var Name_anim: Animation

    private lateinit var imgformula: ImageView
    private lateinit var txtname: TextView

    @SuppressLint("CutPasteId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textLogo = findViewById<TextView>(R.id.Name)

        val typeface = Typeface.createFromAsset(assets, "pricedown bl.otf")
        textLogo.typeface = typeface

        Formula_anim = AnimationUtils.loadAnimation(this, R.anim.formula_animation)
        Name_anim = AnimationUtils.loadAnimation(this, R.anim.name_animation)

        imgformula = findViewById(R.id.Formula)
        txtname = findViewById(R.id.Name)

        imgformula.animation = Formula_anim
        txtname.animation = Name_anim

        Handler().postDelayed({
            val intent = Intent(this, StartScreen::class.java)
            startActivity(intent)
            finish()
        }, SPLASH_SCREEN.toLong())
    }
}