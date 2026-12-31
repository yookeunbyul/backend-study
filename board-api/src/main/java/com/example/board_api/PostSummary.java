package com.example.board_api;

import java.time.OffsetDateTime;

public record PostSummary(Long id, String title, String nickname, OffsetDateTime createdAt) {
}