package com.Craftsman.KidsWallet.repository;

import com.Craftsman.KidsWallet.entity.SpendingLimit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface SpendingLimitRepo extends JpaRepository<SpendingLimit, Integer> {

    List<SpendingLimit> findByChildId(Long childId);
    Optional<SpendingLimit> findByChildIdAndCategory(Long childId, String category);

}
