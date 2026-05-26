package com.notesApp.notesApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.notesApp.notesApp.Entity.Note;
import com.notesApp.notesApp.service.NoteService;

@RestController
@RequestMapping("/notes")
@CrossOrigin(origins = "http://localhost:5173")
public class NoteController {
    @Autowired
    private NoteService service;

    @GetMapping
    public List<Note> getNotes() {
        return service.getAllNotes();
    }

    @PostMapping
    public Note addNote(@RequestBody Note note) {
        return service.addNote(note);
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable("id") Integer id) {
        service.deleteNote(id);
    }

    @PutMapping("/{id}")
    public Note updateNote(
            @PathVariable("id") Integer id,
            @RequestBody Note note) {
        return service.updateNote(id, note);
    }

    @PatchMapping("/{id}")
    public Note patchNote(
            @PathVariable("id") Integer id,
            @RequestBody Note note) {
        return service.patchNote(id, note);
    }
}
