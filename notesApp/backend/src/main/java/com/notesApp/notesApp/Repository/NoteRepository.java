package com.notesApp.notesApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.notesApp.notesApp.Entity.Note;

public interface NoteRepository extends JpaRepository<Note,Integer>{

}
