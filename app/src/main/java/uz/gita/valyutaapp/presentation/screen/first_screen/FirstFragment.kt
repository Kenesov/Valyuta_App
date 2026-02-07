package uz.gita.valyutaapp.presentation.screen.first_screen

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import dev.androidbroadcast.vbpd.viewBinding
import uz.gita.valyutaapp.R
import uz.gita.valyutaapp.databinding.FragmentFirstBinding
import uz.gita.valyutaapp.presentation.adapter.ValyutaAdapter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class FirstFragment : Fragment(R.layout.fragment_first) {

    private val binding by viewBinding(FragmentFirstBinding::bind)

    private val viewModel by viewModels<FirstViewModel> { FirstViewModelFactory() }

    private val adapter = ValyutaAdapter { valyuta ->
        val bundle = bundleOf(
            "id" to valyuta.id,
            "ccy" to valyuta.ccy,
            "ccyNmUz" to valyuta.ccyNmUz,
            "rate" to valyuta.rate,
            "diff" to valyuta.diff,
            "nominal" to valyuta.nominal,
            "flagUrl" to valyuta.flagUrl
        )
        findNavController().navigate(R.id.action_firstFragment_to_secondFragment, bundle)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        setupRecyclerView()
        setupObservers()

        val today = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())
        binding.txtDate.text = today
    }

    private fun setupRecyclerView() {
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FirstFragment.adapter
        }
    }

    private fun setupObservers() {
        viewModel.currencies.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }

        viewModel.error.observe(viewLifecycleOwner) { message ->
            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
        }

    }

}