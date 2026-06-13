package org.example.resttest;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IRepository extends JpaRepository<User, Integer> {
    @Override
    Page<User> findAll(Pageable pageable);

    @Override
    Optional<User> findById(Integer integer);

    Optional<User> findByLogin(String login);


}
