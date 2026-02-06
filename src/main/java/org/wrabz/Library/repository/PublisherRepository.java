package org.wrabz.Library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.wrabz.Library.entity.Publisher;

@Repository
public interface PublisherRepository extends JpaRepository<Publisher,Integer> {
    //no need to any code
}
