package com.example.board_api;

import java.time.OffsetDateTime;

public record PostDetail(Long id, String title, String content, String nickname, OffsetDateTime createdAt) {
}