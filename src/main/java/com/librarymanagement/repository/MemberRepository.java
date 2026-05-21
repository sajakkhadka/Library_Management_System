package com.librarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.librarymanagement.model.Member;

public interface MemberRepository extends JpaRepository<Member,Long>{

}
