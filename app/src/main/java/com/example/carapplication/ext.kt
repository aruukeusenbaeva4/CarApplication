package com.example.carapplication

import android.widget.ImageView
import com.bumptech.glide.Glide

fun ImageView.loadImage(name: String){
   Glide.with(this).load(name).into(this)
}