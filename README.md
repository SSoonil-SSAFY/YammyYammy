# 냠냠코치 (Java Track) - 1회차 관통 프로젝트

식단 분석을 활용한 개인 맞춤형 건강 코칭 서비스 콘솔 애플리케이션입니다.
본 README 는 **회원 관리 기능**과 **게시판(커뮤니티) 기능** 구현 내용을 중심으로 정리합니다.

---

## 팀원 소개

| 이름 | 담당 기능 | GitHub |
|---|---|---|
| 권순일 | 커뮤니티(게시판) | [@SSoonil](https://github.com/SSoonil) |
| 김효연 | 회원가입(회원 관리) | [@koryeon](https://github.com/koryeon) |

---

## 1. 프로젝트 개요

- **프로젝트명**: 냠냠코치 (NyamNyam Coach)
- **개발 언어**: Java 17+
- **개발 환경**: STS (Spring Tool Suite), 콘솔 기반 실행
- **데이터 저장 방식**: 파일 기반 저장 (File I/O), JSON 직렬화/역직렬화
- **사용 라이브러리**: GSON (또는 Jackson)
- **구조**: UI(Menu) - Manager - Repository - Domain 4계층 구조

---

## 2. 실행 방법

1. 프로젝트를 클론 또는 다운로드합니다.
   ```bash
   git clone <repository-url>
   ```
2. IDE(STS/Eclipse)에서 Java 프로젝트로 임포트합니다.
3. 필요한 라이브러리(GSON 등)를 빌드 경로에 추가합니다.
4. `Main` 클래스를 실행합니다.
   ```bash
   java -cp bin;lib/* main.Main   # Windows
   java -cp bin:lib/* main.Main   # Mac/Linux
   ```
5. 콘솔 메뉴에 따라 회원가입 → 로그인 → 게시판 이용 순으로 진행합니다.

---

## 3. 구현 기능 설명

### 3.1 회원 관리 기능 (필수)

| 요구사항 번호 | 기능명 | 설명 |
|---|---|---|
| F106 | 회원가입 | 아이디, 비밀번호, 이름 등 정보를 입력받아 신규 회원을 등록 |
| F107 | 회원 조회 | 로그인한 사용자가 본인의 회원 정보를 조회 |
| F108 | 회원 수정 | 로그인한 사용자가 본인의 회원 정보(프로필 등)를 수정 |
| F109 | 회원 삭제/비활성화 | 회원 탈퇴 또는 계정 비활성화 처리 |
| F110 | 로그인/로그아웃 | 아이디·비밀번호 검증 후 로그인 상태 관리, 로그인 여부에 따라 메뉴 노출 제어 |

**주요 처리 흐름**
- `MemberMenu` → 입력값(아이디 중복, 빈값 등) 검증 → `MemberManager` 호출
- `MemberManager` → 회원가입 규칙 처리(중복 검사, 초기 상태값 설정 등) → `MemberRepository` 위임
- `MemberRepository` → 메모리(Map<String, Member>) 저장 및 `member.json` 파일 입출력 담당
- 로그인 성공 시 세션(현재 로그인 사용자)을 관리하여 이후 메뉴 접근 제어에 활용

### 3.2 게시판(커뮤니티) 기능 (추가)

| 요구사항 번호 | 기능명 | 설명 |
|---|---|---|
| F114 | 게시판 | 식단 리뷰, 전문가, 자유 게시판 등 게시글 작성/조회/수정/삭제(CRUD) |
| F115 | 댓글 | 게시글에 대한 댓글 작성/조회/수정/삭제(CRUD) |

**주요 처리 흐름**
- `BoardMenu` → 게시판 종류 선택(식단 리뷰 / 전문가 / 자유) → 글 작성·조회·수정·삭제 입력 처리
- `BoardManager` → 게시글 등록 시 작성자(로그인 회원) 정보 매핑, 수정/삭제 시 작성자 본인 확인 로직 처리
- `BoardRepository` → 게시글 컬렉션 관리(List/Map) 및 `board.json` 파일 저장/로드
- `CommentMenu` / `CommentManager` / `CommentRepository` → 게시글 ID 기준으로 댓글 목록 연동, CRUD 처리

---

## 4. 폴더 구조

```
YammyYammy/
 ├─ src/
 │   ├─ (default package)
 │   │   ├─ Page.java                # 콘솔 화면(메뉴) 출력 및 사용자 입력 처리 (UI 역할)
 │   │   └─ YammyYammy.java          # 프로그램 진입점(main 메서드)
 │   │
 │   ├─ community/
 │   │   ├─ Board.java               # 게시글 도메인 클래스
 │   │   ├─ BoardManager.java        # 게시판 기능 인터페이스 (CRUD 명세)
 │   │   └─ BoardManagerImpl.java    # 게시판 CRUD 및 데이터 저장/로드 구현체
 │   │
 │   └─ user/
 │       ├─ IUserManager.java        # 회원 관리 기능 인터페이스 (회원가입/로그인 등 명세)
 │       ├─ User.java                # 회원 도메인 클래스
 │       └─ UserManagerImpl.java     # 회원 관리 기능 구현체 (회원가입/조회/수정/삭제/로그인)
 │
 └─ lib/
     └─ gson-2.10.1.jar              # JSON 직렬화/역직렬화 라이브러리
```

## 5. 클래스 역할 요약

- **Page**: 콘솔 메뉴 출력과 사용자 입력을 담당하는 UI 클래스. 입력값 검증 후 `UserManagerImpl`, `BoardManagerImpl` 호출 및 결과 출력
- **YammyYammy**: 프로그램 시작점. `Page`를 실행하여 전체 흐름을 구동
- **User / IUserManager / UserManagerImpl**
  - `User`: 아이디, 비밀번호, 이름 등 회원 정보를 담는 도메인 클래스
  - `IUserManager`: 회원가입/조회/수정/삭제/로그인 기능의 인터페이스 명세
  - `UserManagerImpl`: 인터페이스를 구현하여 실제 회원 CRUD 로직과 GSON 기반 파일 저장/로드 처리
- **Board / BoardManager / BoardManagerImpl**
  - `Board`: 게시글(제목, 내용, 작성자 등) 도메인 클래스
  - `BoardManager`: 게시글 등록/조회/수정/삭제 기능의 인터페이스 명세
  - `BoardManagerImpl`: 인터페이스를 구현하여 실제 게시판 CRUD 로직과 GSON 기반 파일 저장/로드 처리
- **gson-2.10.1.jar**: 회원·게시글 데이터를 JSON으로 직렬화/역직렬화하는 데 사용되는 외부 라이브러리

> 본 프로젝트는 Manager 기능을 인터페이스(`IUserManager`, `BoardManager`)와 구현체(`UserManagerImpl`, `BoardManagerImpl`)로 분리하여, 다형성을 적용하고 향후 Repository 등 저장 방식 확장이 용이하도록 설계되었습니다.

---

