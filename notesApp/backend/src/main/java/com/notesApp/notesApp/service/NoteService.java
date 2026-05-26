package com.notesApp.notesApp.service;

import com.notesApp.notesApp.Entity.Note;
import com.notesApp.notesApp.Repository.NoteRepository;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NoteService {
    @Autowired
    private NoteRepository repository;

    public List<Note> getAllNotes() {
        return repository.findAll();
    }

    public Note addNote(Note note) {
        return repository.save(note);
    }

    public void deleteNote(Integer id) {
        System.out.println("Deleting ID: " + id);
        repository.deleteById(id);
    }

    public Note updateNote(Integer id, Note updateNote) {
        Note existingNote = repository.findById(id)
                .orElseThrow();

        existingNote.setTitle(updateNote.getTitle());
        existingNote.setContent(updateNote.getContent());

        return repository.save(existingNote);
    }

    public Note patchNote(Integer id, Note partialNote) {
        Note existingNote = repository.findById(id)
                .orElseThrow();

        if (partialNote.getTitle() != null) {
            existingNote.setTitle(partialNote.getTitle());
        }

        if (partialNote.getContent() != null) {
            existingNote.setContent(partialNote.getContent());
        }

        return repository.save(existingNote);
    }
}
