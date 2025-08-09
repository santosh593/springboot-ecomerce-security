package com.ecom.testing.respository;

import com.ecom.testing.model.CustomerRole;
import com.ecom.testing.model.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface RoleRespository extends JpaRepository<Roles, Long> {
    Optional<Roles> findByRoleName(CustomerRole enumRole);
}
