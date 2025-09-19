package com.hrynyk.demo.jwtutils;

import com.hrynyk.demo.entity.Contact;
import com.hrynyk.demo.pojo.ContactDTO;
import com.hrynyk.demo.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class JwtUserDetailsService implements UserDetailsService {
    @Autowired
    ContactService contactService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        ContactDTO contact = contactService.findByEmail(username);
        return new User(contact.getEmail(),
                "",
                new ArrayList<>());
    }

}