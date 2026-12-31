package com.example.board_api;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class PostRepository {

    private final JdbcClient jdbcClient;

    public PostRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List<PostSummary> findAll() {
        return jdbcClient.sql("""
                SELECT p.id, p.title, m.nickname, p.created_at
                FROM posts p
                JOIN members m ON p.member_id = m.id
                ORDER BY p.created_at DESC, p.id DESC
                """)
                .query(PostSummary.class)
                .list();
    }

    public Optional<PostDetail> findById(Long id) {
        return jdbcClient.sql("""
                SELECT p.id, p.title, p.content, m.nickname, p.created_at
                FROM posts p
                JOIN members m ON p.member_id = m.id
                WHERE p.id = :id;
                """)
                .param("id", id)
                .query(PostDetail.class)
                .optional();
    }

    public int deleteById(Long id) {
        return jdbcClient.sql("DELETE FROM posts WHERE id = :id;")
                .param("id", id)
                .update(); // 숫자로 돌려줌
    }

    public int update(Long id, String title, String content) {
        return jdbcClient.sql("" +
                "UPDATE posts SET title = :title, content = :content WHERE id = :id")
                .param("id", id)
                .param("title", title)
                .param("content", content)
                .update(); // 숫자로 돌려줌
    }

    public Long save(String title, String content, Long memberId) {
        return jdbcClient.sql("""
                INSERT INTO posts (title, content, member_id)
                VALUES (:title, :content, :memberId)
                RETURNING id
                """)
                .param("title", title)
                .param("content", content)
                .param("memberId", memberId)
                .query(Long.class)
                .single();
    }
}