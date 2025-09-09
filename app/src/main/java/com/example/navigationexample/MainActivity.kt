package com.example.navigationexample

import android.R.attr.name
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.navigationexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding //membuat parameter binding

    private val launcherToThirdActivity = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            result ->
        if(result.resultCode == RESULT_OK) {
            val data = result.data

            val nama = data?.getStringExtra("new_name")

            binding.txtHello.text = "Updated Main Activity ${nama}"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater) //assign binding

        setContentView(binding.root) //untuk memunculkan UI

        //untuk menghandle UI interaction dan render data
        with(binding) {
            txtHello.text = "Selamat Datang"

            btnNext.setOnClickListener {
                var intentToSecondActivity = Intent(this@MainActivity, SecondActivity::class.java)
                intentToSecondActivity.putExtra("name", "Rizky Laksmitha")

                startActivity(intentToSecondActivity)
            }

            btnToThird.setOnClickListener {
                // yang membuat Main Activity, tujuannya ke Third Activity
                val intentToThirdActivity = Intent(this@MainActivity, ThirdActivity::class.java)

                launcherToThirdActivity.launch(intentToThirdActivity)
            }

        }
    }
}