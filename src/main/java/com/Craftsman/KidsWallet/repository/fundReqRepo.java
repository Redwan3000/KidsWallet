package com.Craftsman.KidsWallet.repository;

import com.Craftsman.KidsWallet.entity.fundReq;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface fundReqRepo extends JpaRepository<fundReq, Integer> {

    List<fundReq> findByChildId(Long childId);


}
