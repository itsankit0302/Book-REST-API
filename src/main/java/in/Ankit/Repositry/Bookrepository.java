package in.Ankit.Repositry;



import org.springframework.data.jpa.repository.JpaRepository;

import in.Ankit.entity.Book;

public interface Bookrepository extends JpaRepository<Book, Long> {
}
