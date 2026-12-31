package com.example.board_api;

import org.springframework.stereotype.Service;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public Long createPost(CreatePostRequest request) {
        Long memberId = 1L; // 로그인을 만들기 전까지 임시
        return postRepository.save(request.title(), request.content(), memberId);
    }
}