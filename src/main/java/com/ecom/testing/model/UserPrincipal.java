package com.ecom.testing.model;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

public class UserPrincipal implements UserDetails {
    private static final long serialVersionUID = 1L;
    private final Customer customer;

    public UserPrincipal(Customer customer) {
        this.customer=customer;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Set<Roles> roles = customer.getRoles();

//        Set<String> collect = roles.stream().map(role ->{
//            System.out.println( role.getRoleName().toString());
//            return role.getRoleName().toString();
//        }).collect(Collectors.toSet());
//        System.out.println(collect);

        return roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_"+role.getRoleName().toString())).collect(Collectors.toSet());

    }

    @Override
    public String getPassword() {
        return customer.getPassword();
    }

    @Override
    public String getUsername() {
        return customer.getUserName();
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
