package pl.coderslab;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class MockBookService implements BookService {
    private List<Book> list;

    public MockBookService() {
        this.list = new ArrayList<>();
        list.add(new Book(1L, "9788372781230", "Ania z Zielonego Wzgórza", "Lucy Maud Montgomery", "Wydawnictwo Literackie", "przygodowa"));
        list.add(new Book(2L, "9788308043931", "Wyspa skarbów", "Robert Louis Stevenson", "Nasza Księgarnia", "przygodowa"));
        list.add(new Book(3L, "9788375781276", "Tomek w krainie kangurów", "Alfred Szklarski", "Muza", "przygodowa"));
        list.add(new Book(4L, "9788376728027", "Robinson Crusoe", "Daniel Defoe", "Greg", "akcja"));
        list.add(new Book(5L, "9788372783393", "Podróże Guliwera", "Jonathan Swift", "Zielona Sowa", "przygodowa"));
        list.add(new Book(6L, "9788324587285", "W 80 dni dookoła świata", "Juliusz Verne", "Olesiejuk", "przygodowa"));

    }

    @Override
    public List<Book> getBooks() {
        return list;
    }

    @Override
    public Optional<Book> get(Long id) {
        return list.stream().filter(book -> book.getId().equals(id)).findFirst();
    }

    @Override
    public void add(Book book) {
        Long newId = (list.get(list.size() - 1).getId()) + 1;
        book.setId(newId);
        list.add(book);

    }

    @Override
    public void delete(Long id) {
        list.removeIf(book -> book.getId().equals(id));
    }

    @Override
    public void update(Book book) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId().equals(book.getId())) {
                list.set(i, book);
                break;
            }
        }

    }
}
