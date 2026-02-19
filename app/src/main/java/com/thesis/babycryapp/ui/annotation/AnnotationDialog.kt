package com.thesis.babycryapp.ui.annotation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.thesis.babycryapp.data.local.CryType
import com.thesis.babycryapp.databinding.DialogAnnotationBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class AnnotationDialog : BottomSheetDialogFragment() {

    private var _binding: DialogAnnotationBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AnnotationViewModel by viewModels()

    companion object {
        private const val ARG_CRY_ID = "cry_id"

        fun newInstance(cryId: String) = AnnotationDialog().apply {
            arguments = Bundle().apply { putString(ARG_CRY_ID, cryId) }
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = DialogAnnotationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val cryId = arguments?.getString(ARG_CRY_ID) ?: return

        setupAnnotationButtons(cryId)
    }

    private fun setupAnnotationButtons(cryId: String) {
        val buttons = mapOf(
            binding.btnHunger to CryType.HUNGER,
            binding.btnSleepy to CryType.SLEEPY,
            binding.btnPain to CryType.PAIN,
            binding.btnDiscomfort to CryType.DISCOMFORT,
            binding.btnGas to CryType.GAS,
            binding.btnUnknown to CryType.UNKNOWN
        )

        buttons.forEach { (button, cryType) ->
            button.setOnClickListener {
                viewLifecycleOwner.lifecycleScope.launch {
                    viewModel.saveAnnotation(cryId, cryType, null)
                    dismiss()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
