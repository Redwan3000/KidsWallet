package com.Craftsman.KidsWallet.repository;

import com.Craftsman.KidsWallet.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WalletRepo extends JpaRepository<Wallet, Integer> {

    Optional<Wallet> findById(int id);

}
