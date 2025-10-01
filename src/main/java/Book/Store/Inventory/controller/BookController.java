package Book.Store.Inventory.controller;

import Book.Store.Inventory.model.Book;
import Book.Store.Inventory.service.BookService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@Data
@RequestMapping("/books")
public class BookController {
    private final BookService service;

    @GetMapping("/")
    public String home() {
        // redirect root URL to books list
        return "redirect:/books";
    }

    @GetMapping
    public String list(@RequestParam(required = false) String q, Model model) {
        List<Book> books = (q == null || q.isBlank()) ? service.findAll() : service.search(q);
        model.addAttribute("books", books);
        model.addAttribute("q", q);
        return "books/list";
    }
    @GetMapping("/new")
    public String createForm(Model model){
        model.addAttribute("book",new Book());
        return "books/form";
    }
    @PostMapping
    public String save(@Valid @ModelAttribute("book") Book book, BindingResult br, RedirectAttributes ra){
        if (br.hasErrors()) return "books/form";
        service.save(book);
        ra.addFlashAttribute("success","Book saved successfully!");
        return "redirect:/books";
    }


    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model){
        Book book = service.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid id: " + id));
        model.addAttribute("book", book);
        return "books/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra){
        service.deleteById(id);
        ra.addFlashAttribute("success", "Book deleted.");
        return "redirect:/books";
    }
}
