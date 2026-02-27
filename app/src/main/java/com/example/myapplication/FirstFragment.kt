package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class FirstFragment :Fragment(R.layout.first_fragment)  {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var btn = view.findViewById<Button>(R.id.clickbtn)

        btn.setOnClickListener {
            findNavController().navigate(R.id.action_firsFragment_to_secondFragment)
        }
    }
}