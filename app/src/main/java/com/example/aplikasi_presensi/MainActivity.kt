package com.example.aplikasi_presensi // <-- PASTIKAN INI SESUAI NAMA PACKAGE ANDA

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.example.aplikasi_presensi.databinding.ActivityMainBinding
import com.example.aplikasi_presensi.DialogExit // <-- TAMBAHKAN BARIS INI

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mendapatkan data dari strings.xml
        val statusArray = resources.getStringArray(R.array.attendance_status)

        // Membuat Adapter untuk Spinner
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusArray)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        // Mengatur adapter ke Spinner
        binding.spinnerStatus.adapter = adapter

        // Menambahkan listener untuk item yang dipilih pada Spinner
        binding.spinnerStatus.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val selectedItem = parent.getItemAtPosition(position).toString()
                if (selectedItem == "Sakit" || selectedItem == "Izin") {
                    binding.editTextKeterangan.visibility = View.VISIBLE
                } else {
                    binding.editTextKeterangan.visibility = View.GONE
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // Kosongkan saja
            }
        }

        // Menambahkan listener untuk klik tombol submit
        // Menambahkan listener untuk klik tombol submit
        binding.btnSubmit.setOnClickListener {
            val datePicker = binding.datePicker
            val selectedDate = "${datePicker.dayOfMonth}/${datePicker.month + 1}/${datePicker.year}"

            val timePicker = binding.timePicker
            // KODE YANG DIPERBAIKI: Langsung pakai .hour dan .minute karena minSdk >= 23
            val selectedTime = String.format("%02d:%02d", timePicker.hour, timePicker.minute)

            val selectedStatus = binding.spinnerStatus.selectedItem.toString()

            var keterangan = ""
            if (binding.editTextKeterangan.visibility == View.VISIBLE) {
                keterangan = binding.editTextKeterangan.text.toString()
            }

            val resultMessage = "Presensi Berhasil:\n" +
                    "Tanggal: $selectedDate\n" +
                    "Waktu: $selectedTime\n" +
                    "Status: $selectedStatus\n" +
                    "Keterangan: $keterangan"

            Toast.makeText(this, resultMessage, Toast.LENGTH_LONG).show()
        }

        // Menangani tombol kembali
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                // Memanggil class DialogExit yang sudah dibuat
                val dialog = DialogExit()
                dialog.show(supportFragmentManager, "dialogExit")
            }
        })
    }
}