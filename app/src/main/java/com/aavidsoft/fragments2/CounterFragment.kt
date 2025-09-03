package com.aavidsoft.fragments2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.aavidsoft.fragments2.databinding.CounterFragmentBinding

class CounterFragment(count: Int) : Fragment() {

    var count = 0

    init {
        this.count = count
    }

    private lateinit var counterFragmentBinding: CounterFragmentBinding

    constructor() : this(0)

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        counterFragmentBinding = CounterFragmentBinding.inflate(layoutInflater)
        initViews()
        initListeners()
        return counterFragmentBinding.root
    }

    private fun initViews() {
        counterFragmentBinding.txtCount.text = "$count"
    }

    private fun initListeners() {
        counterFragmentBinding.btnPlus.setOnClickListener {
            counterFragmentBinding.txtCount.text = "${++count}"
        }

        counterFragmentBinding.btnMinus.setOnClickListener {
            counterFragmentBinding.txtCount.text = "${--count}"
        }
    }

    fun resetCount(count : Int) {
        this.count = count
        counterFragmentBinding.txtCount.text = "$count"
    }
}