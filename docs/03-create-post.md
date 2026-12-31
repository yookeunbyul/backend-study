# 글 등록 API

날짜: 2026-12-31

## 오늘 한 것

- start.spring.io에서 기본 틀을 받아 Spring Boot 서버를 켰다. (12-30 시작)
- 서버를 PostgreSQL에 연결했다.
- `POST /posts`로 보낸 글이 DB에 저장되게 만들었다.

## 요청 흐름

```
fetch ──POST /posts──▶ PostController ──▶ PostService ──▶ PostRepository ──INSERT──▶ PostgreSQL
콘솔  ◀── "글 번호: 8" ── PostController ◀── PostService ◀── PostRepository ◀──── 8 ─────┘
```

| 파일 | 맡은 일 | 이럴 때 고친다 |
|---|---|---|
| Controller | 요청 받고 응답하기 | 주소를 바꿀 때 |
| Service | 업무 규칙, 일의 순서 | "하루 10개까지" 같은 규칙을 넣을 때 |
| Repository | DB에 SQL 보내기 | INSERT에 칸을 추가할 때 |

- 같은 `/posts`라도 GET과 POST는 다른 함수가 받는다.
- `@RequestBody`가 JSON을 Java 객체(`CreatePostRequest`)에 담아준다.
- 필요한 객체는 직접 `new` 하지 않고 생성자로 받는다. Spring이 만들어서 넣어준다(의존성 주입).
- 작성자 번호는 프론트가 보낸 값을 믿으면 안 된다. 로그인을 만들기 전까지 1번 회원으로 고정했다.
- 비밀번호는 git에 올라가지 않는 `application-local.properties`에 둔다.

## 막힌 것과 해결

- `/posts`를 만들었는데 404가 나왔다. 서버를 다시 켜지 않아서였다. 로그의 `Started` 시각을 보면 알 수 있다.
- `Failed to configure a DataSource`: DB 라이브러리만 넣고 주소를 안 알려줘서 서버가 안 켜졌다.
- `PostRepository.java`에 Controller 코드를 넣어서 빨간 표시가 났다. 파일 이름과 `public class` 이름은 같아야 한다.
- 생성자를 빼먹었다. `final`로 만든 자리는 생성자에서 꼭 채워야 한다.
- 제목 없이 보내면 500이 나온다. DB의 `NOT NULL`이 막아준 것인데, 사용자의 실수이므로 400으로 알려주는 게 맞다. (5단계에서 고칠 것)

## 아직 모르는 것

- 따로 적어둔 것 없음
