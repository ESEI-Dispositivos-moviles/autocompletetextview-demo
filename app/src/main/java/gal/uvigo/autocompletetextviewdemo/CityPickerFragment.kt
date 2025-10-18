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

        // TODO 02. Get the array of values we will display in the UI component
        val cities = resources.getStringArray(R.array.cities)

        // TODO 03. Create an ArrayAdapter that will inflate the component with items based upon the data provided
        // simple_dropdown_item_1line is one of the built-in layouts included in the sdk

        // TODO 04. We plug the adapter into the component
        binding.autoCity.setAdapter(
            ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, cities)
        )

        // TODO 05. Show the dropdown when the user clicks on the component
        // TODO 05.01. Make sure it is not necessary to type any character to show the dropdown
        binding.autoCity.threshold = 0

        // TODO 05.02. Show the dropdown when the component grabs the focus
        binding.autoCity.setOnFocusChangeListener { v, hasFocus ->
            if (hasFocus) (v as AutoCompleteTextView).showDropDown()
        }

        // TODO 06. Update text in the UI when the user selects an item from the dropdown
        binding.autoCity.setOnItemClickListener { _, _, pos, _ ->
            binding.textChosen.text = "Chosen: ${cities[pos]}"
        }
    }
}
