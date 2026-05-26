// UserRepository.java
package org.example.session10.repository;
import org.example.session10.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}