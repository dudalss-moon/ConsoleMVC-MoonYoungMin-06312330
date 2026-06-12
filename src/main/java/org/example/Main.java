package org.example;

import org.example.controller.NoteController;
import org.example.model.NoteRepository;
import org.example.view.NoteView;

public class Main {

    public static void main(String[] args) {
        NoteRepository repository = new NoteRepository();
        NoteView       view       = new NoteView();
        NoteController controller = new NoteController(repository, view);

        controller.run();
    }
}
