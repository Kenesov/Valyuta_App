package uz.gita.valyutaapp.presentation.screen.second_screen

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import dev.androidbroadcast.vbpd.viewBinding
import uz.gita.valyutaapp.R
import uz.gita.valyutaapp.databinding.FragmentSecondBinding
import uz.gita.valyutaapp.utils.CurrencyFlagUtil
import java.text.DecimalFormat

class SecondFragment : Fragment(R.layout.fragment_second) {

    private val binding by viewBinding(FragmentSecondBinding::bind)
    private var ccy: String = "USD"
    private var ccyNmUz: String = "AQSH dollari"
    private var rate: Double = 0.0
    private var nominal: Int = 1
    private var flagUrl: String = ""

    private val decimalFormat = DecimalFormat("#,##0.00")

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        arguments?.let {
            ccy = it.getString("ccy", "sum")
            ccyNmUz = it.getString("ccyNmUz", "mening dollari")
            rate = it.getString("rate", "0")?.toDoubleOrNull() ?: 0.0
            nominal = it.getString("nominal", "1")?.toIntOrNull() ?: 1
            flagUrl = it.getString("flagUrl", "")
        }

        setupUI()
        setupListeners()
    }

    private fun setupUI() {
        binding.textValyuta.text = ccy
        Glide.with(this)
            .load(flagUrl)
            .circleCrop()
            .into(binding.imageFlag)

        if (ccy == "UZS") {
            binding.textValyuta2.text = "USD"
            Glide.with(this)
                .load(CurrencyFlagUtil.getFlagUrl("USD", 40))
                .circleCrop()
                .into(binding.imageFlag2)

            binding.valyutaCurs.text = "1 UZS = ${decimalFormat.format(1.0 / rate)} USD"
        } else {
            binding.textValyuta2.text = "UZS"
            Glide.with(this)
                .load(CurrencyFlagUtil.getFlagUrl("UZS", 40))
                .circleCrop()
                .into(binding.imageFlag2)


            val ratePerUnit = rate / nominal
            binding.valyutaCurs.text = "1 $ccy = ${decimalFormat.format(ratePerUnit)} UZS"
        }

        binding.editAmount.setText("1000.00")
        calculateConversion()
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }
        binding.editAmount.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                calculateConversion()
            }
        })
    }


    private fun calculateConversion() {
        val amountText = binding.editAmount.text.toString()
        val amount = amountText.toDoubleOrNull() ?: 0.0
        val result = if (ccy == "UZS") {
            amount / rate
        } else {
            val ratePerUnit = rate / nominal
            amount * ratePerUnit
        }
        binding.textConvertedAmount.text = decimalFormat.format(result)
    }


}