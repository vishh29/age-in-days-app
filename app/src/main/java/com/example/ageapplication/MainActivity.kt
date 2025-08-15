package com.example.ageapplication

import android.app.DatePickerDialog
import android.app.ProgressDialog.show
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.DatePicker
import android.widget.Toast
import androidx.annotation.RequiresApi
import com.example.ageapplication.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    @RequiresApi(Build.VERSION_CODES.N)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnDatePicker.setOnClickListener {view -> clickDatePicker(view)
            Toast.makeText(this, "Select Date", Toast.LENGTH_LONG).show()
        }

        }
    @RequiresApi(Build.VERSION_CODES.N)
    fun clickDatePicker(view: View){
        val myCalendar = Calendar.getInstance()
        val year = myCalendar.get(Calendar.YEAR)
        val month = myCalendar.get(Calendar.MONTH)
        val day = myCalendar.get(Calendar.DAY_OF_MONTH)

        val  dpd = DatePickerDialog(this, DatePickerDialog.OnDateSetListener { view, year, month, dayOfMonth ->
            Toast.makeText(this, "$year year, ${month + 1}month, $dayOfMonth day", Toast.LENGTH_LONG).show()

            val selectedDate = "$dayOfMonth/${month + 1}/$year"

            binding.tvSelectedDate.text = selectedDate

            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH)

            val theDate = sdf.parse(selectedDate)

            var selectedDateInMinutes = theDate!!.time / 86400000

            var currentDate = sdf.parse(sdf.format(System.currentTimeMillis()))

            var currentDateInMinutes = currentDate!!.time / 86400000

            var differenceInMinutes = currentDateInMinutes - selectedDateInMinutes

            binding.tvAgeInMinutes.text = differenceInMinutes.toString()

                                                                  }
                , year
                , month
                , day)

        dpd.datePicker.setMaxDate( Date().time - 86400000)
        dpd.show()
    }
}

class ActivityMainBinding {

}


