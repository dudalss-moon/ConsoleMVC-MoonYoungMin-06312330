package org.example.controller;

import org.example.model.Note;
import org.example.model.NoteRepository;
import org.example.view.NoteView;

import java.util.List;
import java.util.Optional;

public class NoteController {

    private final NoteRepository repository;
    private final NoteView view;

    public NoteController(NoteRepository repository, NoteView view) {
        this.repository = repository;
        this.view = view;
    }

    public void run() {
        while (true) {
            view.showMenu();
            String choice = view.readInput("");

            switch (choice) {
                case "1" -> listNotes();
                case "2" -> createNote();
                case "3" -> deleteNote();
                case "0" -> { return; }
                default  -> view.showError("잘못된 선택입니다.");
            }
        }
    }

    // ── 전체 조회 ─────────────────────────────────────────

    private void listNotes() {
        List<Note> notes = repository.findAll();
        view.showNotes(notes);
    }

    // ── 메모 작성 ─────────────────────────────────────────

    private void createNote() {
        String title   = view.readInput("제목");
        String content = view.readInput("내용");

        if (title.isEmpty()) {
            view.showError("제목은 비워둘 수 없습니다.");
            return;
        }

        Note saved = repository.save(title, content);
        view.showSuccess("메모가 저장되었습니다.");
        view.showNoteDetail(saved);
    }

    // ── 메모 삭제 ─────────────────────────────────────────

    private void deleteNote() {
        listNotes();
        int id = view.readInt("삭제할 메모 ID");

        Optional<Note> target = repository.findById(id);
        if (target.isEmpty()) {
            view.showError("ID " + id + " 메모를 찾을 수 없습니다.");
            return;
        }

        repository.deleteById(id);
        view.showSuccess("ID " + id + " 메모가 삭제되었습니다.");
    }
}
