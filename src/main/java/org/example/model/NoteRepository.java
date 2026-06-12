package org.example.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class NoteRepository {

    private final List<Note> notes = new ArrayList<>();
    private int nextId = 1;

    public Note save(String title, String content) {
        Note note = new Note(nextId++, title, content);
        notes.add(note);
        return note;
    }

    public List<Note> findAll() {
        return List.copyOf(notes);
    }

    public Optional<Note> findById(int id) {
        return notes.stream()
                .filter(n -> n.getId() == id)
                .findFirst();
    }

    public boolean deleteById(int id) {
        return notes.removeIf(n -> n.getId() == id);
    }
}
