package com.bib.HomeRentalManagementSystem.bl.service.user;

import com.bib.HomeRentalManagementSystem.persistence.dao.user.UserRepository;
import com.bib.HomeRentalManagementSystem.persistence.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Invalid email or password"));

        return new UserDetailsImpl(user);
    }
}
