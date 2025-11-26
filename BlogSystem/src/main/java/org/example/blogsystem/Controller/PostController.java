package org.example.blogsystem.Controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.blogsystem.Api.ApiResponse;
import org.example.blogsystem.Model.Post;
import org.example.blogsystem.Service.PostService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/post")
@AllArgsConstructor
public class PostController {

    private  final PostService postService;

    @GetMapping("/get")
    public ResponseEntity getAllPost(){
        return ResponseEntity.status(200).body(postService.getAllPosts());
    }



    @PostMapping("/add")
    public ResponseEntity addPost(@Valid @RequestBody Post post , Errors errors){

        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        int result = postService.addPost(post);

            if(result==1){
                return ResponseEntity.status(400).body(new ApiResponse("user not found"));
            } else if (result==2) {
                return ResponseEntity.status(400).body(new ApiResponse("category not found"));

            }else{
                return ResponseEntity.status(200).body(new ApiResponse("Post is added"));
            }

    }


    @PutMapping("/update/{id}")
    public ResponseEntity updatePost(@PathVariable Integer id, @Valid @RequestBody Post post, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        int result = postService.updatePost(id, post);

        if(result==1){
            return ResponseEntity.status(400).body(new ApiResponse("post not found"));
        } else if (result==2) {
            return ResponseEntity.status(400).body(new ApiResponse("user not found"));

        }else if (result==3){
            return ResponseEntity.status(400).body(new ApiResponse("category not found"));
        }else {
            return ResponseEntity.status(200).body(new ApiResponse("post is added"));
        }

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity deletePost(@PathVariable Integer id){

        boolean isDeleted = postService.deletePost(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Post deleted"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Post not found"));
    }



//3
    @GetMapping("/get-id/{id}")
    public ResponseEntity getPostById(@PathVariable Integer id){
        Post post = postService.getPostById(id);
        if(post==null){
            return ResponseEntity.status(400).body(new ApiResponse("Not found"));
        }
        return ResponseEntity.status(200).body(post);
    }

//4
    @GetMapping("/get-user-post/{id}")
    public ResponseEntity getUserPost(@PathVariable Integer id){

        List<Post> PostUser = postService.getUserPost(id);
        if (PostUser.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No post for this user"));
        }

        return ResponseEntity.status(200).body(PostUser);
    }


//5
    @GetMapping("/get-post-by-title/{title}")
    public ResponseEntity getPostByTitle(@PathVariable String title){

        Post postTitleT = postService.getPostByTitle(title);
        if (postTitleT == null){
            return ResponseEntity.status(400).body(new ApiResponse("No post with this title"));
        }

        return ResponseEntity.status(200).body(postTitleT);
    }

//6
    @GetMapping("/before-date/{date}")
    public ResponseEntity getPostsBeforeDate(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date) {
        List<Post> posts = postService.getPostsBeforeDate(date);

        if (posts.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No post before this date"));
        }
        return ResponseEntity.status(200).body(posts);
    }
//7
    @GetMapping("/get-post-by-category/{categoryId}")
    public ResponseEntity getPostsByCategory(@PathVariable Integer categoryId) {
        List<Post> postByCategory = postService.getPostsByCategoryId(categoryId);

        if (postByCategory.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No post with this category"));
        }

        return ResponseEntity.status(200).body(postByCategory);
    }


//8
    @GetMapping("/publish-range/{startDate}/{endDate}")
    public ResponseEntity getPostsByPublishDateRange(@PathVariable LocalDate startDate, @PathVariable LocalDate endDate) {
        List<Post> postByRange = postService.findPostsByPublishDateRange(startDate, endDate);

        if (postByRange.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No post with this range"));
        }

        return ResponseEntity.status(200).body(postByRange);
    }



    @GetMapping("/get-post-keyword/{keyword}")
    public ResponseEntity getPostsByKeywordInContent(@PathVariable String keyword) {
        List<Post> postByKeyword = postService.getPostsByKeywordInContent(keyword);

        if (postByKeyword.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No post contain this key word"));
        }

        return ResponseEntity.status(200).body(postByKeyword);
    }










}
