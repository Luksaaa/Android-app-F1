package com.example.f1

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.os.Handler
import android.view.KeyEvent
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

@Suppress("CAST_NEVER_SUCCEEDS", "UNUSED_EXPRESSION")
class StartScreen : AppCompatActivity() {

    @SuppressLint("ClickableViewAccessibility", "MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_start_screen)
        val myRef = FirebaseDatabase.getInstance().getReferenceFromUrl("https://formula1-6b02c-default-rtdb.europe-west1.firebasedatabase.app/")
        val typeface = Typeface.createFromAsset(assets, "pricedown bl.otf")

        val play = findViewById<Button>(R.id.Play)
        val SPLASH_SCREEN = 10
        val username = findViewById<TextView>(R.id.username)
        val txt = findViewById<TextView>(R.id.txt)
        val points = findViewById<TextView>(R.id.points)
        val formula = findViewById<ImageView>(R.id.formula)
        val formulaUser = findViewById<ImageView>(R.id.formulaUser)
        val colorpick = findViewById<ImageView>(R.id.colorpick)
        var pom = true
        var ColorSelected = Color.rgb(102, 102, 102)

        val btn1 = findViewById<Button>(R.id.Color1)
        val btn2 = findViewById<Button>(R.id.Color2)
        val btn3 = findViewById<Button>(R.id.Color3)
        val btn4 = findViewById<Button>(R.id.Color4)
        val btn5 = findViewById<Button>(R.id.Color5)
        val btn6 = findViewById<Button>(R.id.Color6)
        val btn7 = findViewById<Button>(R.id.Color7)
        val btn8 = findViewById<Button>(R.id.Color8)
        val btn9 = findViewById<Button>(R.id.Color9)

        val color1 = Color.rgb(5, 215, 160)
        val color2 = Color.rgb(245, 220, 80)
        val color3 = Color.rgb(210, 35, 35)
        val color4 = Color.rgb(110, 180, 245)
        val color5 = Color.rgb(245, 125, 220)
        val color6 = Color.rgb(160, 40, 45)
        val color7 = Color.rgb(255, 140, 150)
        val color8 = Color.rgb(55, 110, 165)
        val color9 = Color.rgb(255, 185, 60)

        val colorMap = listOf(
            color1, color2,color3,color4,color5,
            color6,color7,color8,color9
        )

        points.typeface = typeface
        txt.typeface = typeface
        play.typeface = typeface
        username.typeface = typeface

        val hashMap = hashMapOf<String, HashMap<String,Any>>()
        var BoughtColors = mutableListOf<Any>()
        var PomhashMap=hashMapOf<String, Any>()

        points.text = intent.getLongExtra("Coin", 0).toString()
        username.text = intent.getStringExtra("Username")

        colorpick.isVisible = false
        pom = true
        txt.isVisible = false

        listOf(btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9).forEach { btn ->
            btn.isEnabled = false
        }

        listOf(btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9).forEach { btn ->
            btn.isVisible = false
        }

        username.setOnKeyListener { v, keyCode, event ->
            if (keyCode == KeyEvent.KEYCODE_ENTER && event.action == KeyEvent.ACTION_UP) {
                // Call the hideSoftInputFromWindow method to hide the keyboard
                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(username.windowToken, 0)
                return@setOnKeyListener true
            }
            false
        }


            formula.setOnClickListener {
            if (pom) {

                pom = false
                colorpick.isVisible = true
                txt.isVisible = false
                username.isVisible = false

                listOf(btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9).forEach { btn ->
                    btn.isEnabled = true
                }

                listOf(btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9).forEach { btn ->
                    btn.isVisible = true
                }

                val buttons = listOf(btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9)
                for (button in buttons) {
                    if (button.text == "❌") {
                        button.text = ""
                    }
                }

                fun buyButton(button: Button, selectedColor: Int, cost: Long) {
                    if (button.text == "✅") {
                        button.text = "✅"
                        Toast.makeText(this, "Color selected", Toast.LENGTH_LONG).show()
                        formulaUser.setColorFilter(selectedColor)
                        ColorSelected = selectedColor

                        if(!(BoughtColors.contains(colorMap.indexOf(selectedColor).toLong()))){
                            BoughtColors.add(colorMap.indexOf(selectedColor))
                        }

                        myRef.child("Users").child(username.text.toString().lowercase()).child("Score").setValue(points.text.toString().toLong())
                        myRef.child("Users").child(username.text.toString().lowercase()).child("SelectedColor").setValue(colorMap.indexOf(selectedColor))
                        myRef.child("Users").child(username.text.toString().lowercase()).child("BoughtColors").setValue(BoughtColors)

                    } else if (points.text.toString().toLong() >= cost) {
                        button.text = "✅"
                        points.text = (points.text.toString().toLong() - cost).toString()
                        Toast.makeText(this, "Successfully purchased", Toast.LENGTH_LONG).show()
                        ColorSelected = selectedColor
                        intent.putExtra("Coin", points.text)


                        if(!(BoughtColors.contains(colorMap.indexOf(selectedColor).toLong()))){
                            BoughtColors.add(colorMap.indexOf(selectedColor))
                        }

                        myRef.child("Users").child(username.text.toString().lowercase()).child("Score").setValue(points.text.toString().toLong())
                        myRef.child("Users").child(username.text.toString().lowercase()).child("SelectedColor").setValue(colorMap.indexOf(selectedColor))
                        myRef.child("Users").child(username.text.toString().lowercase()).child("BoughtColors").setValue(BoughtColors)

                    } else {
                        button.text = "❌"
                        Toast.makeText(this, "Earn more coins", Toast.LENGTH_SHORT).show()
                    }
                }

                val onClickListener = View.OnClickListener { view ->
                    when (view) {
                        btn1 -> buyButton(btn1, color1, 400)
                        btn2 -> buyButton(btn2, color2, 700)
                        btn3 -> buyButton(btn3, color3, 1200)
                        btn4 -> buyButton(btn4, color4, 1800)
                        btn5 -> buyButton(btn5, color5, 2400)
                        btn6 -> buyButton(btn6, color6, 3100)
                        btn7 -> buyButton(btn7, color7, 4300)
                        btn8 -> buyButton(btn8, color8, 5600)
                        btn9 -> buyButton(btn9, color9, 6969)
                    }
                }

                val buttonss = arrayOf(btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9)

                for (button in buttonss) {
                    button.setOnClickListener(onClickListener)
                }

            } else {
                pom = true
                colorpick.isVisible = false
                txt.isVisible = false
                username.isVisible = true

                listOf(btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9).forEach { btn ->
                    btn.isEnabled = false
                }

                listOf(btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9).forEach { btn ->
                    btn.isVisible = false
                }
            }
        }

        play.setOnClickListener {

            if (username.length() != 0 && username.length() <= 10) {
                Handler().postDelayed({

                    txt.isVisible = false
                    val intent = Intent(this, Game::class.java)
                    intent.putExtra("Username", username.text.toString())

                    if (ColorSelected == Color.rgb(102, 102, 102))
                        intent.putExtra("Color", Color.rgb(102, 102, 102))
                    else
                        intent.putExtra("Color", ColorSelected)
                    startActivity(intent)
                    finish()
                }, SPLASH_SCREEN.toLong())
            } else {
                if (username.length() > 10) {
                    Toast.makeText(this, "10 letters max", Toast.LENGTH_SHORT).show()
                    txt.isVisible = false
                    colorpick.isVisible = false
                    username.isVisible = true
                    listOf(btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9).forEach { btn ->
                        btn.text = ""
                    }
                    listOf(btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9).forEach { btn ->
                        btn.isEnabled = false
                    }
                } else {
                    txt.isVisible = true
                    colorpick.isVisible = false
                    username.isVisible = true
                    listOf(btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9).forEach { btn ->
                        btn.text = ""
                    }

                    listOf(btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9).forEach { btn ->
                        btn.isEnabled = false
                    }
                }
            }
        }


        myRef.child("Users").addValueEventListener(object: ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                for (name in snapshot.children) {
                    PomhashMap=hashMapOf<String, Any>()
                    for(pnts in name.children){
                        PomhashMap.put(pnts.key.toString(),pnts.value as Any)
                    }
                    hashMap.put(name.key.toString().lowercase(), PomhashMap)
                }

                if((hashMap.containsKey(username.text.toString()))&&(hashMap.getValue(username.text.toString().lowercase()).containsKey("BoughtColors"))){

                    BoughtColors= hashMap.getValue(username.text.toString().lowercase()).getValue("BoughtColors") as MutableList<Any>

                    val buttons = arrayOf(btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9)

                    for (color in BoughtColors) {
                        buttons[color.toString().toInt()].text = "✅"
                        txt.isVisible = false
                    }
                }

                if(hashMap.containsKey(username.text.toString())&&hashMap.getValue(username.text.toString().lowercase()).containsKey("SelectedColor")){
                    ColorSelected=colorMap.get(hashMap.getValue(username.text.toString().lowercase()).getValue("SelectedColor").toString().toInt())
                    formulaUser.setColorFilter(ColorSelected)
                }
            }
            override fun onCancelled(error: DatabaseError) {

            }
        })

    }
}



