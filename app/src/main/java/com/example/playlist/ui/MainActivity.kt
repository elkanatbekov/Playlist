package com.example.playlist.ui

import android.os.Bundle
import android.os.PersistableBundle
import android.view.LayoutInflater
import androidx.navigation.fragment.NavHostFragment
import com.example.playlist.R
import com.example.playlist.base.BaseActivity
import com.example.playlist.databinding.ActivityMainBinding

class MainActivity : BaseActivity<ActivityMainBinding>() {

    override fun inflateViewBinding(layoutInflater: LayoutInflater): ActivityMainBinding {
        return ActivityMainBinding.inflate(layoutInflater)
    }
    override fun initView() {

    }

    override fun initListener() {

    }

}