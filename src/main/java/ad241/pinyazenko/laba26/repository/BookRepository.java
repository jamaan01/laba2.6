package ad241.pinyazenko.laba26.repository;

import ad241.pinyazenko.laba26.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}