package fr.miage.m1.oil_demo.repositories;

import fr.miage.m1.oil_demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByIdAndFirstName(Long id, String firstName);
}
