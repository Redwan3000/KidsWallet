package com.Craftsman.KidsWallet.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "fund_requests")
public class fundReq {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;


    @ManyToOne
    @JoinColumn(name = "child_id", nullable = false)
    private User child;


    @Column(nullable = false)
    private Double amount;

    @Column()
    private String reason;

    @Column(nullable = false)
    private LocalDateTime requesting_time=LocalDateTime.now();

    private LocalDateTime review_time;

    @Column(nullable = false)
    private String status = "PENDING";


}
