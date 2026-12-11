package kz.atu.irsaliev.weatherdiary.ui.detail

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kz.atu.irsaliev.weatherdiary.R
import kz.atu.irsaliev.weatherdiary.databinding.ActivityCityDetailBinding
import kz.atu.irsaliev.weatherdiary.model.Note
import kz.atu.irsaliev.weatherdiary.ui.note.NoteEditActivity
import kz.atu.irsaliev.weatherdiary.util.IntentKeys
import kz.atu.irsaliev.weatherdiary.util.applySystemBarsPadding

class CityDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCityDetailBinding
    private lateinit var adapter: NoteAdapter
    private val viewModel: CityDetailViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityCityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setTitle(R.string.title_city_detail)

        binding.textCityName.text = intent.getStringExtra(IntentKeys.CITY_NAME).orEmpty()

        adapter = NoteAdapter(
            onNoteClick = { note -> openNote(note) },
            onDeleteClick = { note -> confirmDeleteNote(note) }
        )
        binding.recyclerNotes.layoutManager = LinearLayoutManager(this)
        binding.recyclerNotes.adapter = adapter

        viewModel.notes.observe(this) { notes ->
            adapter.submitList(notes)
            binding.textEmptyNotes.visibility = if (notes.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.fabAddNote.setOnClickListener { openNote(null) }
    }

    private fun openNote(note: Note?) {
        val intent = Intent(this, NoteEditActivity::class.java).apply {
            putExtra(IntentKeys.CITY_ID, viewModel.cityId)
            putExtra(IntentKeys.NOTE_ID, note?.id ?: -1L)
        }
        startActivity(intent)
    }

    private fun confirmDeleteNote(note: Note) {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.dialog_delete_note_title)
            .setMessage(R.string.dialog_delete_note_message)
            .setNegativeButton(R.string.action_cancel, null)
            .setPositiveButton(R.string.action_delete) { _, _ ->
                viewModel.deleteNote(note)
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
