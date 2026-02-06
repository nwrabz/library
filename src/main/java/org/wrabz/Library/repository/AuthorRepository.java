package org.wrabz.Library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.wrabz.Library.entity.Author;

@Repository
public interface AuthorRepository extends JpaRepository<Author,Integer> {
    //no need to any code
}
