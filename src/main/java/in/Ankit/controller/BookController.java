package in.Ankit.controller;



import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.Ankit.Repositry.Bookrepository;
import in.Ankit.entity.Book;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final Bookrepository Bookrepository;

    public BookController(Bookrepository Bookrepository) {
        this.Bookrepository = Bookrepository;
    }

    // Get all books
    @GetMapping
    public List<Book> getAllBooks() {
        return Bookrepository.findAll();
    }

    // Get book by id
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Optional<Book> book = Bookrepository.findById(id);
        return book.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // Create new book
    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return Bookrepository.save(book);
    }

    // Update book by id
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book bookDetails) {
        Optional<Book> optionalBook = Bookrepository.findById(id);
        if (optionalBook.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Book book = optionalBook.get();
        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setPrice(bookDetails.getPrice());

        return ResponseEntity.ok(Bookrepository.save(book));
    }

    // Delete book by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        if (!Bookrepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Bookrepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
