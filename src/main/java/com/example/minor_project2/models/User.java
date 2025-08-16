package com.example.minor_project2.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Collectors;

@Entity
@Getter
@Setter
@AllArgsConstructor
public class User implements UserDetails {

    private static final String DELIMITER = ":";

    public User() {
        super();
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) // indexing
    private Integer id;


    @Column(unique = true)    // indexing
    private String username;

    private String password;   // pwd

    private String authorities;       // [admin, librarian, hod ] --> admin#librarian#hod

    private Integer sourceEntityId;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return Arrays.stream(this.authorities.split(DELIMITER))
//                .map(authority -> new SimpleGrantedAuthority(authority))
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }




    @Override
    public String getPassword() {
        return this.password;
    }



    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

}
