package com.shiksha.foodapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.shiksha.foodapp.adapter.BurgerAdapter
import com.shiksha.foodapp.databinding.FragmentHomeBinding
import com.shiksha.foodapp.home.HomeViewModel

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: BurgerAdapter

    // Initialize ViewModel
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.burgerRecyclerView.layoutManager = GridLayoutManager(requireContext(), 2)

        // Observe burger list from ViewModel
        viewModel.burgerList.observe(viewLifecycleOwner) { burgers ->
            adapter = BurgerAdapter(burgers)
            binding.burgerRecyclerView.adapter = adapter
        }

        val spacing = resources.getDimensionPixelSize(R.dimen.grid_spacing)
        binding.burgerRecyclerView.addItemDecoration(SpacesItemDecoration(2, spacing, true))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
