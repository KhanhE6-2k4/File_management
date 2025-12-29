package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.filemanager.FileManagerActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        Log.d("MainActivity", "Starting FileManagerActivity")
        
        // Mở trực tiếp File Manager
        val intent = Intent(this, FileManagerActivity::class.java)
        startActivity(intent)
        finish()
    }
}
