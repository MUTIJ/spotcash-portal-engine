package com.tangazoletu.spotcashPortalEngine.config.security;


import com.tangazoletu.spotcashPortalEngine.entity.SpUser;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.util.ObjectUtils;

import java.util.Collection;


@Getter
public class SecurityUser  implements UserDetails {
    private final SpUser apiUser;

    public SecurityUser(SpUser apiUser) { this.apiUser = apiUser;}

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null; //Todo: Implementation to get all the Roles of the user
    }

    @Override
    public String getPassword() { return apiUser.getPassword();}

    @Override
    public String getUsername() { return apiUser.getUsername(); }

    @Override
    public boolean isAccountNonExpired() {
        return !ObjectUtils.isEmpty(apiUser.getInTrash()) && !apiUser.getInTrash().equalsIgnoreCase("YES");
    }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() {
        return !ObjectUtils.isEmpty(apiUser.getActiveStatus()) && apiUser.getActiveStatus() == 1;
    }

}
