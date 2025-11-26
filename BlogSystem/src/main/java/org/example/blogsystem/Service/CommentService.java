package org.example.blogsystem.Service;

import lombok.AllArgsConstructor;
import org.example.blogsystem.Model.Comment;
import org.example.blogsystem.Model.Post;
import org.example.blogsystem.Model.User;
import org.example.blogsystem.Repository.CommentRepository;
import org.example.blogsystem.Repository.PostRepository;
import org.example.blogsystem.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class CommentService {
    private  final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private  final PostRepository postRepository;

    public List<Comment> getAllComment(){
        return commentRepository.findAll();
    }


    public  int addComment (Comment comment){

        User user = userRepository.getUserById(comment.getUserId());
        Post post = postRepository.getPostsById(comment.getPostId());

        if(user== null){
            return 1; //user not found
        }
        if(post == null){
            return  2; //post not found
        }

        comment.setCommentDate(LocalDate.now());
       commentRepository.save(comment);
       return 3;

    }

    public  int updateComment (Integer commentId, Comment comment){
        Comment oldComment = commentRepository.getCommentById(commentId);
        User user = userRepository.getUserById(comment.getUserId());
        Post post = postRepository.getPostsById(comment.getPostId());
        if(oldComment==null){
            return 1; // comment found
        }


        oldComment.setContent(comment.getContent());
        oldComment.setCommentDate(LocalDate.now());

        if(user == null){
            return 2; //user not found
        }
        if(post == null){
            return 3; //category not found
        }


        commentRepository.save(oldComment);
        return 4; //done

    }


    public Boolean deleteComment (Integer id){
        Comment comment= commentRepository.getCommentById(id);

        if(comment==null){
            return false;
        }
        commentRepository.delete(comment);
        return true;
    }



    public Comment getCommentById(Integer id){

        return commentRepository.getCommentById(id);
    }
//10
    public  List<Comment> getCommentsForUser (Integer id){
        return commentRepository.takeAllCommentByUser(id);
    }












}
