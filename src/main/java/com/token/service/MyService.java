package com.token.service;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.token.UserDetailsImpl;
import com.token.dao.UserRepo;
import com.token.entity.User;

@Service
public class MyService implements UserDetailsService{

    @Autowired
    private UserRepo userRepo;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        System.out.println(username);
        Optional<User> opt = userRepo.findByUsername(username);
        if(opt.isPresent()) {
            User user = opt.get(); //username password role
            System.out.println(user);
            return new UserDetailsImpl(user);
        }
        else {
            throw new UsernameNotFoundException("USER NOT FOUND");
        }
    }

}

