package com.et.enabledafrica.repository;


import com.et.enabledafrica.entity.VerificationToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface VerificationTokenRepository<VerificationToken> extends JpaRepository<com.et.enabledafrica.entity.VerificationToken, Long> {
  VerificationToken findByToken(String verificationToken);
}
