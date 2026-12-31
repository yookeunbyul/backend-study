package com.example.board_api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/posts")
    public List<PostSummary> getPosts() {
        return postService.getPosts();
    }

    @GetMapping("/posts/{id}")
    public PostDetail getPost(@PathVariable Long id) {
        return postService.getPost(id);
    }

    @DeleteMapping("/posts/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePost(@PathVariable Long id) {
        postService.deletePost(id);
    }

    @PutMapping("/posts/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updatePost(@PathVariable Long id, @RequestBody UpdatePostRequest request) {
        postService.updatePost(id,request);
    }

    @PostMapping("/posts")
    public String createPost(@RequestBody CreatePostRequest request) {
        Long id = postService.createPost(request);
        return "저장했어! 글 번호: " + id;
    }
}