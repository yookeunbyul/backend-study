# 글 조회·수정·삭제 API

날짜: 2026-12-31

## 오늘 한 것

| 하고 싶은 것 | 요청 | SQL | 성공하면 |
|---|---|---|---|
| 목록 보기 | `GET /posts` | `SELECT` + `JOIN` | 200 |
| 글 하나 보기 | `GET /posts/7` | `SELECT ... WHERE` | 200 |
| 고치기 | `PUT /posts/7` | `UPDATE ... WHERE` | 204 |
| 지우기 | `DELETE /posts/7` | `DELETE ... WHERE` | 204 |

## 요청 흐름

```
PUT /posts/7  { title, content }
  ↓
Controller   주소에서 7(@PathVariable), 본문에서 제목과 내용(@RequestBody)을 꺼냄
  ↓
Service      바뀐 줄이 0개면 404
  ↓
Repository   UPDATE 실행, 바뀐 줄 수를 돌려줌
```

- 목록 응답에는 내용(`content`)을 뺀다. 화면에 안 쓰는 데이터를 보내지 않기 위해서다. 그래서 `PostSummary`와 `PostDetail`을 나눴다.
- 닉네임은 `members`를 JOIN해서 가져온다.
- `@RestController`가 Java 객체를 JSON으로 바꿔서 보낸다.
- `Optional`은 "없을 수도 있다"는 뜻이다. 없을 때 어떻게 할지는 Service가 정한다.

### 상태 코드

- 204: 성공했고 돌려줄 내용은 없다.
- 400: 요청 모양이 잘못됐다. 404: 찾는 것이 없다.
- 500: 서버에서 예상하지 못한 에러가 났다.

## 막힌 것과 해결

- 없는 글(999)을 조회하니 500이 나왔다. `.single()`은 결과가 꼭 하나 있어야 해서다. `.optional()`과 `orElseThrow`로 바꿔 404가 나오게 했다.
- 코드는 맞는데 IntelliJ에 빨간 줄이 보였다. 컴파일해보니 성공했다. 헷갈리면 실행해서 확인한다.

## 아직 모르는 것

- 딱히 없음
