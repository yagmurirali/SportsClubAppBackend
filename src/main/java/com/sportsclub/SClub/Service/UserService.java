package com.sportsclub.SClub.Service;

import com.sportsclub.SClub.Repository.UserRepository;
import com.sportsclub.SClub.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    public User register(User user){
        return userRepository.save(user);
    }

    public Optional<User> login(String username, String password){
        return userRepository.findByUsernameAndPassword(username, password);
    }

    public List<User> getAllMembers() {
        return userRepository.findByRole(User.Role.MEMBER);
    }

    public List<User> getMembersWithoutCourses() {
        return userRepository.findByRoleAndRemainingCourses(User.Role.MEMBER, 0);
    }


    public Optional<User> getById(Long uid){
        return userRepository.findById(uid);
    }

    public void decreaseRemainingCourses(Long uid){
        userRepository.findById(uid).ifPresent(user -> {
            int current = user.getRemainingCourses();
            if(current>0){
                user.setRemainingCourses(current - 1);
                userRepository.save(user);
            }
        });
    }

    public void increaseRemainingCourses(Long uid){
        userRepository.findById(uid).ifPresent(user-> {
            user.setRemainingCourses(user.getRemainingCourses()+1);
            userRepository.save(user);
        });
    }

    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

}
