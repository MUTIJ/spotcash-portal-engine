package com.tangazoletu.spotcashPortalEngine.repo;

import com.tangazoletu.spotcashPortalEngine.entity.SpUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;

@Repository
public interface SpUsersRepo extends JpaRepository<SpUser, Long> {
    SpUser findByUsernameEqualsIgnoreCaseAndClientId(String username, BigInteger clientId);
    SpUser findDistinctById(BigInteger id);
}
