package org.example.blogsystem.Controller;

import lombok.RequiredArgsConstructor;
import org.example.blogsystem.Model.Comment;
import org.example.blogsystem.Service.CommentService;
import org.example.blogsystem.Api.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/comment")
public class CommentController {

    private final CommentService commentService;


    @GetMapping("/get")
    public ResponseEntity getAllComments() {
        List<Comment> comments = commentService.getAllComment();
        return ResponseEntity.status(200).body(comments);
    }


    @PostMapping("/add")
    public ResponseEntity addComment(@RequestBody Comment comment) {

        int result = commentService.addComment(comment);

        if (result == 1) {
            return ResponseEntity.status(400)
                    .body(new ApiResponse("User not found"));
        }

        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("Post not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Comment added successfully"));
    }


    @PutMapping("/update/{commentId}")
    public ResponseEntity updateComment(@PathVariable Integer commentId, @RequestBody Comment comment) {

        int result = commentService.updateComment(commentId, comment);

        if (result == 1) {
            return ResponseEntity.status(400)
                    .body(new ApiResponse("Comment not found"));
        }
        if (result == 2) {
            return ResponseEntity.status(400)
                    .body(new ApiResponse("User not found"));
        }
        if (result == 3) {
            return ResponseEntity.status(400)
                    .body(new ApiResponse("Post not found"));
        }

        return ResponseEntity.status(200)
                .body(new ApiResponse("Comment updated "));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteComment(@PathVariable Integer id) {

        Boolean isDeleted = commentService.deleteComment(id);

        if (!isDeleted) {
            return ResponseEntity.status(400).body(new ApiResponse("Comment not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Comment deleted successfully"));
    }

    @GetMapping("/get-comment-by-id/{id}")
    public  ResponseEntity getCommentById(@PathVariable Integer id){
        Comment comment = commentService.getCommentById(id);
        if(comment==null){
            return ResponseEntity.status(400).body(new ApiResponse("not found"));
        }
        return ResponseEntity.status(200).body(comment);
    }

    @GetMapping ("/get-comments-for-user/{userId}")
    public  ResponseEntity getCommentsForUser(@PathVariable Integer userId){
        List<Comment> commentList = commentService.getCommentsForUser(userId);
        if(commentList.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("there is no comments for this user"));
        }
        return ResponseEntity.status(200).body(commentList);
    }

}
