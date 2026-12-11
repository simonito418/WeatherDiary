package kz.atu.irsaliev.weatherdiary.ui.note

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kz.atu.irsaliev.weatherdiary.R
import kz.atu.irsaliev.weatherdiary.databinding.ActivityNoteEditBinding
import kz.atu.irsaliev.weatherdiary.ui.common.messageRes
import kz.atu.irsaliev.weatherdiary.util.DateFormatter
import kz.atu.irsaliev.weatherdiary.util.Validator
import kz.atu.irsaliev.weatherdiary.util.applySystemBarsPadding

class NoteEditActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNoteEditBinding
    private val viewModel: NoteEditViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityNoteEditBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setTitle(
            if (viewModel.isEditing) R.string.title_note_edit else R.string.title_note_new
        )

        binding.buttonDelete.visibility = if (viewModel.isEditing) View.VISIBLE else View.GONE
        binding.buttonSave.setOnClickListener { trySave() }
        binding.buttonDelete.setOnClickListener { confirmDelete() }

        viewModel.note.observe(this) { note ->
            if (note != null) {
                binding.textNoteDate.visibility = View.VISIBLE
                binding.textNoteDate.text = getString(
                    R.string.note_created_at,
                    DateFormatter.formatDateTime(note.createdAt)
                )
                if (!viewModel.textInitialized) {
                    binding.editNote.setText(note.text)
                    viewModel.textInitialized = true
                }
            }
        }

        viewModel.finished.observe(this) { finished ->
            if (finished) finish()
        }
    }

    private fun trySave() {
        val text = binding.editNote.text?.toString().orEmpty()
        val error = Validator.validateNoteText(text)
        binding.layoutNote.error = error?.let { getString(it.messageRes()) }
        if (error != null) return
        viewModel.save(text)
    }

    private fun confirmDelete() {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.dialog_delete_note_title)
            .setMessage(R.string.dialog_delete_note_message)
            .setNegativeButton(R.string.action_cancel, null)
            .setPositiveButton(R.string.action_delete) { _, _ ->
                viewModel.delete()
            }
            .show()
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
