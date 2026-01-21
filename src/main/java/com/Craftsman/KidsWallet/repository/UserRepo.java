package com.Craftsman.KidsWallet.repository;

import com.Craftsman.KidsWallet.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
    List<User> findByParentId(Long parentId);
    List<User> findByRole(String role);

}
