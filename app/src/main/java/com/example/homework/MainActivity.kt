package com.example.homework

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    var buttoncounter = 1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        check = ScrollView(this)
        ll = LinearLayout(this)
        ll.orientation = LinearLayout.VERTICAL
        setContentView(check)
        check.addView(ll)
        createbutton()
    }
    lateinit var ll: LinearLayout
    lateinit var check : ScrollView
    fun createbutton(){
        var newButton = Button(this)
        newButton.text = "Кнопка $buttoncounter"
        newButton.setOnClickListener {
            buttoncounter++
            createbutton()
            newButton.text = "Я больше не активна!"
            newButton.setOnClickListener{
                var t = Toast.makeText(this,"Эта кнопка не работает.", Toast.LENGTH_SHORT)
                t.show()
            }
        }
         ll.addView(newButton)
    }

}