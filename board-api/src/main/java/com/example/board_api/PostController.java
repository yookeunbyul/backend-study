package com.example.board_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/posts")
    public String getPosts() {
        return "글 목록이 나올 자리";
    }

    @PostMapping("/posts")
    public String createPost(@RequestBody CreatePostRequest request) {
        Long id = postService.createPost(request);
        return "저장했어! 글 번호: " + id;
    }
}