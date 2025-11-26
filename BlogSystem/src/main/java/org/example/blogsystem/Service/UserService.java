package org.example.blogsystem.Service;

import lombok.AllArgsConstructor;
import org.example.blogsystem.Model.User;
import org.example.blogsystem.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class UserService  {
    private  final UserRepository userRepository;

    public List<User> getAllUser(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        user.setRegistrationDate(LocalDate.now());
        userRepository.save(user);
    }



    public Boolean updateUser(Integer id, User user){
        User OldUser = userRepository.getUserById(id);

        if (OldUser == null){
            return false;
        }


        OldUser.setUserName(user.getUserName());
        OldUser.setEmail(user.getEmail());
        OldUser.setPassword(user.getPassword());

        userRepository.save(OldUser);
        return true;
    }



    public Boolean deleteUser(Integer id){

        User OldUser = userRepository.getUserById(id);

        if (OldUser == null){
            return false;
        }

        userRepository.delete(OldUser);
        return true;
    }



    public User getById(Integer id){
        return userRepository.getUserById(id);

    }



}
