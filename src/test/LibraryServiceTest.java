import model.Book;
import org.junit.jupiter.api.Test;
import service.LibraryService;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryServiceTest {

    @Test
    void addBookTest() {

        LibraryService service = new LibraryService();

        service.addBook(new Book(1,"Java","Ali"));

        assertEquals(1, service.getBooks().size());
    }
}