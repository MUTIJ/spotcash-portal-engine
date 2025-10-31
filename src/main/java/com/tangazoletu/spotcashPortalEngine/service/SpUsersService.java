package com.tangazoletu.spotcashPortalEngine.service;

import com.tangazoletu.spotcashPortalEngine.entity.SpUser;
import com.tangazoletu.spotcashPortalEngine.repo.SpUsersRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigInteger;

@Service
@RequiredArgsConstructor
public class SpUsersService {
    private final SpUsersRepo spUsersRepo;

    public SpUser getUserByUsernameAndClientId(String username, BigInteger clientId) {
        return spUsersRepo.findByUsernameEqualsIgnoreCaseAndClientId(username, clientId);
    }

    public SpUser getUserById(BigInteger userId) {
        return spUsersRepo.findDistinctById(userId);
    }

}
