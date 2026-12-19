package com.merkit.repo;

import java.util.List;
import java.util.Optional;
import com.merkit.entity.Role;
import com.merkit.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

import com.merkit.entity.User;
import com.merkit.entity.UserRole;

public interface UserRoleRepository extends JpaRepository<UserRole, Long> {

    List<UserRole> findByUser(User user);

    Optional<UserRole> findByUserIdAndRoleId(Long userId, Long roleId);
    Optional<UserRole> findByUserAndRole(User user, Role role);

    void deleteByUserId(Long userId);

}
