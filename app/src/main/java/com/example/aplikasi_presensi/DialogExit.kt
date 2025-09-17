package com.example.aplikasi_presensi // <-- PASTIKAN NAMA PACKAGE INI SESUAI

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment
import com.example.aplikasi_presensi.databinding.DialogExitBinding

class DialogExit : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireActivity())
        val inflater = requireActivity().layoutInflater
        val binding = DialogExitBinding.inflate(inflater)

        // Mengatur listener untuk tombol
        with(binding) {
            btnYes.setOnClickListener {
                // Menutup aplikasi jika tombol "Ya" diklik
                requireActivity().finish()
            }
            btnNo.setOnClickListener {
                // Menutup dialog jika tombol "Tidak" diklik
                dismiss()
            }
        }

        // Mengatur tampilan kustom untuk dialog
        builder.setView(binding.root)
        return builder.create()
    }
}