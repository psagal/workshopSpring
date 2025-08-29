package pl.coderslab;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class BookController {
    private BookService mockBookService;

    public BookController(MockBookService mockBookService) {
        this.mockBookService = mockBookService;
    }
    @RequestMapping("/helloBook")
    public Book helloBook() {
        return new Book(1L, "9788324631766", "Thinking in Java",
                "Bruce Eckel", "Helion", "programming");
    }

    @GetMapping(value = "/books" , produces = "application/json; charset=UTF-8")
    public List<Book> getBooks() {
        return mockBookService.getBooks();
    }

    @GetMapping(value = "/{id}" , produces = "application/json; charset=UTF-8")
    public Book getBookWithId(@PathVariable Long id) {
        if(mockBookService.get(id).isPresent()) {
            return mockBookService.get(id).get();
        } else return new Book();
    }

    @PostMapping(value = "/books" , produces = "application/json; charset=UTF-8")
    public String addBook(@RequestBody Book book) {
        mockBookService.add(book);
        return "Book added";
        // TEST curl -X POST -i -H "Content-Type: application/json" -d '{"isbn":"34321","title":"Thinking in Java", "publisher":"Helion","type":"programming", "author":"Bruce Eckel"}' http://localhost:8080/books
    }

    @PutMapping(value = "/books" , produces = "application/json; charset=UTF-8")
    public String editBook(@RequestBody Book book) {
        if(mockBookService.get(book.getId()).isPresent()) {
            mockBookService.update(book);
            return "redirect:/books";
        }
        return "Something went wrong";
    }

    /*TESTOWANIE
    curl -X PUT http://localhost:8080/books \
  -H "Content-Type: application/json" \
  -d '{
    "id":1,
    "isbn":"32222",
    "title":"Thinking in C#",
    "publisher":"IT Books",
    "type":"programming",
    "author":"Bruce Eckel"
  }'

     */

    @DeleteMapping(value = "/books/{id}" , produces = "application/json; charset=UTF-8")
    public String deleteBook(@PathVariable Long id) {
        mockBookService.delete(id);
        return "Book deleted";
    }
    // TEST curl -X DELETE -i  http://localhost:8080/books/7
}

