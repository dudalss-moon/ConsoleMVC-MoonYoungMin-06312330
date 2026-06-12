# ConsoleMVC

콘솔 기반 메모 관리 앱으로 구현한 **MVC 패턴** 실습 프로젝트입니다.

---

## 프로젝트 구조

```
src/main/java/org/example/
├── Main.java                          # 진입점 — 의존성 조립
├── model/
│   ├── Note.java                      # 데이터 클래스 (id, title, content)
│   └── NoteRepository.java            # 인메모리 CRUD 저장소
├── view/
│   └── NoteView.java                  # 콘솔 입출력 전담
└── controller/
    └── NoteController.java            # 흐름 제어 · 비즈니스 로직
```

---

## MVC 역할 분리

| 계층 | 클래스 | 책임 |
|------|--------|------|
| **Model** | `Note` | 메모 데이터 구조 정의 |
| **Model** | `NoteRepository` | 상태 저장 및 CRUD 연산 |
| **View** | `NoteView` | `System.out` 출력, `Scanner` 입력 — Model 참조 없음 |
| **Controller** | `NoteController` | View 입력 수신 → Repository 호출 → View에 결과 전달 |
| **Main** | `Main` | 객체 생성 및 의존성 주입 후 `controller.run()` 호출 |

---

## 실행 방법

**요구사항:** JDK 17 이상

```bash
# 빌드
./gradlew compileJava

# 실행 (IDE 또는 직접 실행)
# Main.java 의 main() 메서드를 실행합니다.
```

---

## 실행 화면

```
=== 메모 관리 ===
1. 전체 조회
2. 메모 작성
3. 메모 삭제
0. 종료
선택 >
```

---

## 기술 스택

- Java 17
- Gradle 9.3
- JUnit 5 (테스트 프레임워크 설정 포함)
