# SQL 기초

날짜: 2026-12-30

## 오늘 한 것

- Docker로 PostgreSQL(`study-db`)과 pgAdmin(`study-pgadmin`)을 띄웠다.
- `posts` 테이블을 만들고 넣기, 꺼내기, 고치기, 지우기(CRUD)를 직접 해봤다.
- 회원을 `members` 테이블로 나누고 JOIN으로 이어 붙였다.
- 댓글 테이블에 필요한 칸을 설계했다.

## 요청 흐름

```
지금:    pgAdmin ──SQL──▶ PostgreSQL ──▶ 데이터
3단계:   Controller → Service → Repository ──SQL──▶ PostgreSQL ──▶ 데이터
```

- PostgreSQL은 DB를 관리하는 프로그램(DBMS)이다. 데이터 파일은 이 프로그램만 만진다.
- Repository는 서버 안에서 SQL을 보내는 코드이고, 데이터를 갖고 있지 않다.
- Docker 이미지는 실행에 필요한 것을 담은 틀, 컨테이너는 그것을 실행한 것이다.

### 자주 쓰는 SQL

```sql
-- 목록 2페이지 (2개씩). 시각이 같을 수 있어 id까지 정렬 기준에 넣는다
SELECT id, title FROM posts
ORDER BY created_at DESC, id DESC
LIMIT 2 OFFSET 2;

SELECT COUNT(*) FROM posts;

UPDATE posts SET title = '새 제목' WHERE id = 1;
DELETE FROM posts WHERE id = 1;
```

`UPDATE`와 `DELETE`는 `WHERE`가 없으면 모든 줄에 적용된다. 먼저 같은 조건으로 `SELECT`해서 확인한다.

### 테이블을 나누는 이유

글마다 닉네임을 적어두면 닉네임이 바뀔 때 전부 고쳐야 한다. 회원은 `members`에만 두고 글에는 회원 번호(`member_id`)만 남긴다.

```sql
SELECT p.id, p.title, m.nickname
FROM posts p
JOIN members m ON p.member_id = m.id;
```

### 댓글 테이블 설계

| 칸 | 내용 | 외래 키 |
|---|---|---|
| id | 댓글 번호 | |
| content | 댓글 내용 | |
| member_id | 작성자 | members |
| post_id | 달린 게시물 | posts |
| created_at | 작성일 | |

## 막힌 것과 해결

- 제목 없이 INSERT하니 `NOT NULL` 때문에 거절됐다.
- 다음 글의 id가 2가 아니라 3이었다. 실패한 INSERT가 번호를 이미 써버렸기 때문이다. id는 구분용이지 개수가 아니다.
- 없는 회원 번호(999)를 넣으니 외래 키 에러가 났다. 에러의 Detail 줄에 이유가 적혀 있다.
- `ORDER BY DESC`만 쓰면 안 된다. 무엇을 기준으로 정렬할지 칸 이름이 필요하다.

## 아직 모르는 것

- 딱히 없음
