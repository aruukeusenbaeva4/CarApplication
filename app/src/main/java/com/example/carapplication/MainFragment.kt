package com.example.carapplication

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.carapplication.databinding.FragmentMainBinding

class MainFragment : Fragment() {
    private lateinit var binding: FragmentMainBinding
    private lateinit var carAdapter: CarAdapter
    lateinit var carList: List<CarModel>
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initData()
        initView()
    }
    private fun initView(){
        carAdapter = CarAdapter(carList,::onClick)
        binding.rvCar.adapter = carAdapter
    }

    private fun onClick(carModel: CarModel){
        val action = MainFragmentDirections.actionMainFragment2ToDetailFragment2(carModel)
        findNavController().navigate(action)
    }


    private fun initData(){
        carList = listOf(
            CarModel(
            title = "Audi RS6",
            desc = "€185/day",
            stat = "Rented from 18 Aug to 20 Aug",
            Image = "https://www.topgear.com/sites/default/files/2024/12/Original-33220-AUDIRS6PERFORMANCEDEANSMITH31.jpg"
            ),
            CarModel(
                title = "Audi RS6",
                desc = "€185/day",
                stat = "Rented from 18 Aug to 20 Aug",
                Image = "https://www.topgear.com/sites/default/files/2024/12/Original-33220-AUDIRS6PERFORMANCEDEANSMITH31.jpg"
            ),
            CarModel(
                title = "Alfa Romeo Brera",
                desc = "€190/day",
                stat = "Available for Rental",
                Image = "https://i.infocar.ua/i/12/456/1400x936.jpg"
            ),
            CarModel(
                title = "Audi A4",
                desc = "€105/day",
                stat = "Available for Rental",
                Image = "https://upload.wikimedia.org/wikipedia/commons/1/17/Audi_A4_Avant_B9_IMG_1973.jpg"
            ),
            CarModel(
                title = "Volkswagen Passat CC",
                desc = "€85/day",
                stat = "Available for Rental",
                Image = "https://www.topgear.com/sites/default/files/cars-car/image/2015/01/buyers_guide_-_volkswagen_cc_2014_-_front_quarter.jpg"
            )
        )
    }
}
