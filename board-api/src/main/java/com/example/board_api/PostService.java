package com.example.board_api;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public List<PostSummary> getPosts() {
        return postRepository.findAll();
    }

    public PostDetail getPost(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "글을 찾을 수 없어요"));
    }

    public void deletePost(Long id) {
        int count = postRepository.deleteById(id);
        if (count == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "글을 찾을 수 없어요");
        }
    }

    public void updatePost(Long id, UpdatePostRequest request) {
        int count = postRepository.update(id, request.title(), request.content());
        if (count == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "글을 찾을 수 없어요");
        }
    }

    public Long createPost(CreatePostRequest request) {
        Long memberId = 1L; // 로그인을 만들기 전까지 임시
        return postRepository.save(request.title(), request.content(), memberId);
    }
}