package Book.Store.Inventory.service;

import Book.Store.Inventory.model.Book;
import Book.Store.Inventory.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService{
    private final BookRepository repo;

    @Autowired
    public BookServiceImpl(BookRepository repo) {
        this.repo=repo;

    }

    @Override
    public List<Book> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Book> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Book save(Book book) {
        return repo.save(book);
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Book> search(String keyword) {
        return repo.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(keyword,keyword);
    }
}
