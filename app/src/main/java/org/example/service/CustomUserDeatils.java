package org.example.service;

import org.example.entities.UserInfo;
import org.example.entities.UserRoles;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;


import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CustomUserDeatils extends UserInfo implements UserDetails
{
    Collection<? extends  GrantedAuthority> authorities;
    private String username;
    private String password;

    public CustomUserDeatils(UserInfo byUserName){
        this.username=byUserName.getUsername();
        this.password= byUserName.getPassword();
        List<GrantedAuthority> authorityList = new ArrayList<>();
        for(UserRoles userRoles: byUserName.getRoles()){
            authorityList.add( new SimpleGrantedAuthority(userRoles.getName().toUpperCase()));
        }
        this.authorities=authorityList;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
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
