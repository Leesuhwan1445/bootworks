package com.spring.friends.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;

@Table(name = "t_member")
@Data
@Entity
public class Member {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;  //번호

    @Column(nullable = false)
    private String email; //이메일

    @Column(nullable = false)
    private String passwd; //비밀번호

    @Column(length=30, nullable = false)
    private String name;  //이름

    @Column(length=10)
    private String gender; //성별

    @CreationTimestamp
    private Timestamp joinDate; //가입일
}
