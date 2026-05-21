package com.librarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.librarymanagement.model.Role;

public interface RoleRepository extends JpaRepository<Role,Long> {

}
