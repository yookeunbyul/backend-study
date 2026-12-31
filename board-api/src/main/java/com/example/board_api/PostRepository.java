package com.example.board_api;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class PostRepository {

    private final JdbcClient jdbcClient;

    public PostRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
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