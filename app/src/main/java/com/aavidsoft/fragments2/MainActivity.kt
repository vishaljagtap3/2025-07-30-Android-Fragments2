package com.aavidsoft.fragments2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentTransaction
import com.aavidsoft.fragments2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var activityMainBinding: ActivityMainBinding
    private val counterFragments = ArrayList<CounterFragment>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        activityMainBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(activityMainBinding.root)

        initListeners()

    }

    private fun initListeners() {
        activityMainBinding.btnAddCounterFragment.setOnClickListener {
            val fragmentTransaction: FragmentTransaction = supportFragmentManager.beginTransaction()
            val counterFragment = CounterFragment()
            fragmentTransaction.add(R.id.mainContainer, counterFragment, "counterFragment1")
            fragmentTransaction.addToBackStack("some-name-for-back-stack-entry");
            fragmentTransaction.commit()

            counterFragments.add(counterFragment);
        }

        activityMainBinding.btnRemoveCounterFragment.setOnClickListener {
            if (counterFragments.isEmpty()) {
                return@setOnClickListener
            }
            supportFragmentManager.beginTransaction()
                .remove(counterFragments[0])
                .addToBackStack(null)
                .commit()
            counterFragments.removeAt(0)
        }

        activityMainBinding.btnReplaceCounterFragments.setOnClickListener {
            val counterFragment = CounterFragment(100)
            supportFragmentManager.beginTransaction()
                .replace(R.id.mainContainer, counterFragment, null)
                .commit()

            counterFragments.clear()
            counterFragments.add(counterFragment)
        }

        activityMainBinding.btnResetCount.setOnClickListener {
            val count = activityMainBinding.edtCount.text.toString().toInt()
            for(counterFragment in counterFragments) {
                counterFragment.resetCount(count)
            }
        }
    }
}