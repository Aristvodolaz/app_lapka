package com.app.base.presentation
import android.annotation.SuppressLint
import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.viewbinding.ViewBinding
import com.app.base.R
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import javax.inject.Inject

abstract class BaseBindingDialog<ViewBind : ViewBinding>(
    val bindingFactory: (LayoutInflater) -> ViewBind
) : BottomSheetDialogFragment() {


    private var _binding: ViewBind? = null
    val binding get() = _binding!!

    private var isBlocked = false

    private val activeTraces = mutableSetOf<String>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = bindingFactory(layoutInflater)
        return binding.root
    }

    override fun getTheme(): Int {
        return R.style.DialogNavColorStyle
    }

    fun setBlocked(blocked: Boolean) {
        isBlocked = blocked
        updateDialogBehavior()
    }
    fun setStateChangedSize() {
        val behavior = (dialog as BottomSheetDialog).behavior
        behavior.state = BottomSheetBehavior.STATE_EXPANDED
    }

    private fun updateDialogBehavior() {
        dialog?.let {
            (it as? BottomSheetDialog)?.behavior?.apply {
                isHideable = !isBlocked
                isDraggable = !isBlocked
            }
            it.setCancelable(!isBlocked)
        }
    }

    fun scrollToBottom(editText: EditText) {
        editText.setOnFocusChangeListener { v, hasFocus ->
            if (hasFocus) {
                (this.dialog as BottomSheetDialog).behavior.state =
                    BottomSheetBehavior.STATE_EXPANDED
            }
        }
    }



    open fun getDialogBackground(): Int {
        return R.drawable.bg_dialog_window
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onStart() {
        super.onStart()
        dialog?.window?.setBackgroundDrawableResource(getDialogBackground())
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.root.setOnClickListener {

        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState)
        dialog.window?.setDimAmount(0f)
        return dialog
    }
}
