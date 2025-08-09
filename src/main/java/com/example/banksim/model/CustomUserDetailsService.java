package com.example.banksim.model;

import com.example.banksim.repository.User;
import com.example.banksim.repository.UserRepository;
import com.example.frontend.security.config.BankUser;
import com.example.frontend.security.config.SampleUsers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SampleUsers sample;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
        User user;

        System.out.println(sample.userDef.getEmail());
        System.out.println(sample.adminDef.getEmail());
        if (email.equals(sample.userDef.getEmail()) || email.equals(sample.adminDef.getEmail())){
            if(email.equals(sample.userDef.getEmail())){
                System.out.println("----------userDef----------");
                user = sample.userDef;
            }else{
                user = sample.adminDef;
                System.out.println("----------adminDef----------");
            }
        }else{
            user = userRepository.getUserByEmail(email);
            System.out.println("----------UserFromDB----------");
        }


        if(user == null){
            throw new UsernameNotFoundException("User no found");
        }


        BankUser userB = BankUser.builder().email(user.getEmail()).fullName(user.getFullName()).roles(user.getRole().getRole()).password(user.getPasswordHash()).build();

        return userB;
    }
}
