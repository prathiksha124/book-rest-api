package com.theprathiksha.book_rest_api.reposiory;

import com.theprathiksha.book_rest_api.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book,Integer> {

}
