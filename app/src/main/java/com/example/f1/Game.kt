package com.example.f1

import android.annotation.SuppressLint
import android.graphics.Color
import android.graphics.Typeface
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.CountDownTimer
import android.os.Handler
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.core.view.isVisible
import com.google.firebase.database.*

import kotlin.random.Random
import android.content.Intent as Intent

@Suppress("UNREACHABLE_CODE", "CAST_NEVER_SUCCEEDS")
class Game : AppCompatActivity() {
    private lateinit var timer: CountDownTimer

    fun randScore(): Int {
        return Random.nextInt(0, 3)
    }
    fun randScoree(): Int {
        return Random.nextInt(0, 3)
    }
    fun randCoinW(): Long {
        return Random.nextLong(400, 600)
    }

    fun randCoinL(): Long {
        return Random.nextLong(200, 300)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        val myRef = FirebaseDatabase.getInstance().getReferenceFromUrl("https://formula1-6b02c-default-rtdb.europe-west1.firebasedatabase.app/")
        val typeface = Typeface.createFromAsset(assets, "pricedown bl.otf")

        val SPLASH_SCREEN = 100
        val timerView = findViewById<TextView>(R.id.timer)
        val botOne = findViewById<TextView>(R.id.botOneScore)
        val botTwo = findViewById<TextView>(R.id.botTwo)
        val playerScore = findViewById<TextView>(R.id.playerScore)
        val bot1 = findViewById<ImageView>(R.id.bot1)
        val bot2 = findViewById<ImageView>(R.id.bot2)
        val UserFormula = findViewById<ImageView>(R.id.UserFormula)
        val buttnExit = findViewById<Button>(R.id.buttnExit)
        val bgexit = findViewById<ImageView>(R.id.bgexit)
        val username = findViewById<TextView>(R.id.username)

        var randScr1: Int = 0
        var randScr2: Int = 0
        var i = 0
        var coin: Long =0
        val nonColor = Color.rgb(102, 102, 102)

        val usernameString = intent.getStringExtra("Username")?.lowercase()
        var ColorSelected = intent.getIntExtra("Color",nonColor)

        username.setTextColor(ColorSelected)
        UserFormula.setColorFilter(ColorSelected)

        val hashMap = hashMapOf<String, HashMap<String,Any>>()
        var PomhashMap=hashMapOf<String, Any>()

        val handler = Handler()
        val delay: Long = 135

        timerView.typeface = typeface
        botOne.typeface = typeface
        botTwo.typeface = typeface
        playerScore.typeface = typeface
        buttnExit.typeface = typeface
        username.typeface = typeface

        buttnExit.isVisible=false

        timerView.text = ""
        timerView.bringToFront()
        username.text= usernameString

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
            color1, color2,color3,color4,color5,color6,color7,color8,color9
        )

        timer = object : CountDownTimer(3000, 10) {
            override fun onTick(remaining: Long) {
                timerView.text = remaining.toString()
            }

            @SuppressLint("ClickableViewAccessibility", "SetTextI18n")
            override fun onFinish() {

                timerView.text = ""
                botOne.bringToFront()
                botTwo.bringToFront()
                playerScore.bringToFront()
                bot1.bringToFront()
                bot2.bringToFront()
                UserFormula.bringToFront()
                username.bringToFront()

                val click: ImageView = findViewById(R.id.bgcesta)
                var currentScore=0;

                var ItIs=false

                val runnable = object : Runnable {
                    override fun run() {
                        botOne.bringToFront()
                        botTwo.bringToFront()
                        playerScore.bringToFront()
                        timerView.bringToFront()

                        randScr1 += randScore()
                        randScr2 += randScoree()
                        botOne.text = "" + randScr1
                        botTwo.text = "" + randScr2
                        bot1.y -= randScr1-1
                        bot2.y -= randScr2-1
                        handler.postDelayed(this, delay)

                        if((randScr1 >= 50 || randScr2 >= 50) && !ItIs ) {
                            handler.removeCallbacks(this)
                            ItIs=true
                            coin = randCoinL()
                            bgexit.bringToFront()
                            bgexit.setBackgroundColor(Color.TRANSPARENT)
                            buttnExit.bringToFront()
                            timerView.textSize = 21F
                            buttnExit.isVisible = true
                            buttnExit.isVisible = true
                            timerView.text = "You lose😂\nYou have earned $coin coins"
                            intent.putExtra("Color", ColorSelected)

                            if (hashMap.containsKey(usernameString)) {
                                coin+=(hashMap.getValue(username.text.toString())).getValue("Score") as Long
                            }

                            myRef.child("Users").child(username.text.toString().lowercase()).child("Score").setValue(coin)

                            bgexit.bringToFront()
                            bgexit.setBackgroundColor(Color.TRANSPARENT)
                            buttnExit.bringToFront()
                            buttnExit.isVisible = true

                            buttnExit.setOnClickListener {
                                Handler().postDelayed({
                                    val intent = Intent( this@Game, StartScreen::class.java)

                                    intent.putExtra("Coin",coin)
                                    intent.putExtra("Username",usernameString)

                                    startActivity(intent)
                                    finish()
                                }, SPLASH_SCREEN.toLong())
                            }
                        }


                    }
                }
                handler.postDelayed(runnable, delay)
                click.setOnClickListener {
                    i++

                    if (currentScore < 50 && randScr1 < 50 && randScr2 < 50) {
                        UserFormula.y -=22
                        currentScore++
                    }

                    if(currentScore == 50 && !ItIs ) {
                        handler.removeCallbacks(runnable)
                        ItIs=true
                        coin = randCoinW();
                        timerView.textSize = 21F
                        timerView.text = "You win🥳\n You have earned  $coin coins"

                        intent.putExtra("Color", ColorSelected)

                        if (hashMap.containsKey(usernameString)) {
                            coin+=(hashMap.getValue(username.text.toString())).getValue("Score") as Long
                        }

                        myRef.child("Users").child(username.text.toString().lowercase()).child("Score").setValue(coin)

                        bgexit.bringToFront()
                        bgexit.setBackgroundColor(Color.TRANSPARENT)
                        buttnExit.bringToFront()
                        buttnExit.isVisible = true
                    }
                    else if((randScr1 >= 50 || randScr2 >= 50) && !ItIs ) {
                        handler.removeCallbacks(runnable)
                        ItIs=true
                        coin = randCoinL()
                        bgexit.bringToFront()
                        bgexit.setBackgroundColor(Color.TRANSPARENT)
                        buttnExit.bringToFront()
                        timerView.textSize = 21F
                        buttnExit.isVisible = true
                        timerView.text = "You lose😂\nYou have earned $coin coins"
                        intent.putExtra("Color", ColorSelected)

                        if (hashMap.containsKey(usernameString)) {
                            coin+=(hashMap.getValue(username.text.toString())).getValue("Score") as Long
                        }
                        myRef.child("Users").child(username.text.toString().lowercase()).child("Score").setValue(coin)
                    }

                    playerScore.text = "$currentScore"
                    buttnExit.setOnClickListener {
                        Handler().postDelayed({
                            val intent = Intent( this@Game, StartScreen::class.java)

                            intent.putExtra("Coin",coin)
                            intent.putExtra("Username",usernameString)

                            startActivity(intent)
                            finish()
                        }, SPLASH_SCREEN.toLong())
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

                if(hashMap.containsKey(username.text.toString()) && hashMap.getValue(username.text.toString().lowercase()).containsKey("SelectedColor")){

                    ColorSelected = colorMap.get(hashMap.getValue(username.text.toString().lowercase()).getValue("SelectedColor").toString().toInt())

                    username.setTextColor(ColorSelected)
                    UserFormula.setColorFilter(ColorSelected)
                }
            }
            override fun onCancelled(error: DatabaseError) {

            }
        })
    }

    override fun onStart() {
        super.onStart()
        timer.start ()

    }

    override fun onStop() {
        super.onStop()
        timer.cancel()
    }
}

