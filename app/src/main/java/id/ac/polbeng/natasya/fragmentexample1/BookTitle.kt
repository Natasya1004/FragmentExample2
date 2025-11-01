package id.ac.polbeng.natasya.fragmentexample2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import id.ac.polbeng.natasya.fragmentexample1.Coordinator
import id.ac.polbeng.natasya.fragmentexample2.databinding.BookTitlesBinding

// PENTING: Gunakan requireActivity() jika Anda yakin Activity tidak null (Fragment sudah terpasang)

class BookTitle : Fragment(), View.OnClickListener {

    // Deklarasi View Binding dan fungsi onCreateView, onViewCreated, onDestroyView
    // ... (kode yang sudah kita bahas sebelumnya) ...

    private var _binding: BookTitlesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BookTitlesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.learnAp.setOnClickListener(this)
        binding.learnApWithKotlin.setOnClickListener(this)
        binding.minimumAp.setOnClickListener(this)
    }

    override fun onClick(v: View) {
        var index = 0
        when(v.id) {
            R.id.learn_ap -> {
                index = 0
            }
            R.id.learn_ap_with_kotlin -> {
                index = 1
            }
            R.id.minimum_ap -> {
                index = 2
            }
        }

        // --- BLOK KODE YANG DIPERBAIKI ---
        // val activity = activity (BARIS INI DIHAPUS)

        // 1. Ambil Activity yang menampung Fragment (dijamin tidak null)
        val hostActivity = requireActivity()

        // 2. Cek apakah Activity mengimplementasikan Coordinator interface
        if (hostActivity is Coordinator) {
            // 3. Jika ya, Activity secara otomatis di-smart-cast ke tipe Coordinator
            hostActivity.onBookChanged(index)
        }
        // --- AKHIR PERBAIKAN ---
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}