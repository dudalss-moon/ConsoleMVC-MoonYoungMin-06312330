package org.example.view;

import org.example.model.Note;

import java.util.List;
import java.util.Scanner;

public class NoteView {

    private final Scanner scanner = new Scanner(System.in);

    // ── 출력 ─────────────────────────────────────────────

    public void showMenu() {
        System.out.println("\n=== 메모 관리 ===");
        System.out.println("1. 전체 조회");
        System.out.println("2. 메모 작성");
        System.out.println("3. 메모 삭제");
        System.out.println("0. 종료");
        System.out.print("선택 > ");
    }

    public void showNotes(List<Note> notes) {
        if (notes.isEmpty()) {
            System.out.println("저장된 메모가 없습니다.");
            return;
        }
        System.out.println("\n--- 메모 목록 ---");
        for (Note note : notes) {
            System.out.printf("  %s%n", note);
        }
    }

    public void showNoteDetail(Note note) {
        System.out.println("\n--- 메모 상세 ---");
        System.out.printf("  ID    : %d%n", note.getId());
        System.out.printf("  제목  : %s%n", note.getTitle());
        System.out.printf("  내용  : %s%n", note.getContent());
    }

    public void showSuccess(String message) {
        System.out.println("[완료] " + message);
    }

    public void showError(String message) {
        System.out.println("[오류] " + message);
    }

    // ── 입력 ─────────────────────────────────────────────

    public String readInput(String prompt) {
        System.out.print(prompt + " > ");
        return scanner.nextLine().trim();
    }

    public int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readInput(prompt));
            } catch (NumberFormatException e) {
                showError("숫자를 입력해 주세요.");
            }
        }
    }
}
