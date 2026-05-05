package com.springboot.SPT.Ecomerce.security;

import com.springboot.SPT.Ecomerce.entity.User;
import com.springboot.SPT.Ecomerce.exception.NotFoundException;
import com.springboot.SPT.Ecomerce.respository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    public final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username)
                .orElseThrow(()-> new NotFoundException(" User/ Email Not Found"));

        return AuthUser.builder().user(user).build();
    }
}

// const getURL = async ()=> {

