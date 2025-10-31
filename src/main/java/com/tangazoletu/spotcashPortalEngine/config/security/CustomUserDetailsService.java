package com.tangazoletu.spotcashPortalEngine.config.security;

import com.google.gson.Gson;
import com.tangazoletu.spotcashPortalEngine.entity.SpUser;
import com.tangazoletu.spotcashPortalEngine.repo.CrudService;
import com.tangazoletu.spotcashPortalEngine.service.SpUsersService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.*;

@RequiredArgsConstructor
@Component
public class CustomUserDetailsService implements UserDetailsService {
    private static final Logger log = LoggerFactory.getLogger(CustomUserDetailsService.class);
    private final SpUsersService spUsersService;
    private final CrudService crudService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        String[] userDetails = username.split("__:__");

        if(userDetails.length == 2) {
            String user = userDetails[0];
            String organization = userDetails[1].replaceAll("\"", "");
            String query = "SELECT ID,USERNAME,(SELECT UPPER(CLIENT_NAME) FROM SP_CLIENTS WHERE SP_CLIENTS.CLIENT_ID=SP_USERS.CLIENT_ID)CLIENT_NAME, " +
                    "(SELECT UPPER(AGENT_NAME) FROM SP_AGENTS WHERE SP_AGENTS.AGENT_ID=SP_USERS.AGENT_ID)AGENT_NAME, " +
                    "UPPER(:organization)ORGANIZATION FROM SP_USERS WHERE SP_USERS.INTRASH='NO' AND ACTIVE_STATUS=1 " +
                    "AND UPPER(USERNAME) = UPPER(:username) AND CLIENT_ID in (SELECT ID FROM SP_CLIENTS WHERE UPPER(CLIENT_NAME)=UPPER(:organization1) )";

            List<Object[]> results = crudService.fetchWithNativeQuery(query, new HashMap<String, Object>() {{
                put("organization", organization);
                put("username", user);
                put("organization1", organization);
            }}, 0, 1);

            BigDecimal userId = null;
            if(!results.isEmpty()) {
                Object[] result = results.get(0);
                //log.info("User id is {}",result[0]);
                userId = (BigDecimal) result[0];
                String _username = (String) result[1];
                String _clientName = (String) result[2];
                String _agentName = (String) result[3];
                String _organization = (String) result[4];
            }
             //log.info("2User id is {}", userId);
            if(userId == null) throw new UsernameNotFoundException("User not Found");
            SpUser spUser =  spUsersService.getUserById(userId.toBigInteger());
            if(spUser == null) throw new UsernameNotFoundException("User not Found");
            return new SecurityUser(spUser);
        }
        else throw new UsernameNotFoundException("User not Found");
    }

}
