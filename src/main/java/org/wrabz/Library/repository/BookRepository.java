package org.wrabz.Library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.wrabz.Library.entity.Book;

import java.util.List;
@Repository
public interface BookRepository extends JpaRepository<Book,Integer> {

    @Query("""
       SELECT b FROM Book b 
       WHERE LOWER(b.bookName) LIKE LOWER(CONCAT('%', :keyword, '%'))
          OR LOWER(b.serialName) LIKE LOWER(CONCAT('%', :keyword, '%'))
          OR LOWER(b.booksAuthor) LIKE LOWER(CONCAT('%', :keyword, '%'))
          OR LOWER(b.isbn) LIKE LOWER(CONCAT('%', :keyword, '%'))
       """)
    List<Book> findBookByName(@Param("keyword") String keyword);

}
