package gal.uvigo.autocompletetextviewdemo

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.fragment.app.Fragment
import gal.uvigo.autocompletetextviewdemo.databinding.FragmentCityPickerBinding

class CityPickerFragment : Fragment(R.layout.fragment_city_picker) {
    private lateinit var binding: FragmentCityPickerBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding = FragmentCityPickerBinding.bind(view)

        val cities = resources.getStringArray(R.array.cities)

        binding.autoCity.setAdapter(
            ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, cities)
        )

        // Optional: show dropdown on focus
        binding.autoCity.threshold = 0
        binding.autoCity.setOnFocusChangeListener { v, hasFocus ->
            if (hasFocus) (v as AutoCompleteTextView).showDropDown()
        }

        binding.autoCity.setOnItemClickListener { _, _, pos, _ ->
            binding.textChosen.text = "Chosen: ${cities[pos]}"
        }
    }
}
