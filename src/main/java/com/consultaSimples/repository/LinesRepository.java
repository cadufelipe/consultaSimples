package com.consultaSimples.repository;

import com.consultaSimples.entity.Lines;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LinesRepository extends JpaRepository<Lines, Long> {

    Optional<Lines> findById(Long id);

}
