import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BookLibrary {

    private final List<Book> books = new ArrayList<>();

    public BookLibrary(Path path) throws IOException {
        load(path);
    }

    private void load(Path path) throws IOException {
        try (DataInputStream in = new DataInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            int count = in.readInt();
            for (int i = 0; i < count; i++) {
                String author = in.readUTF();
                String title = in.readUTF();
                int year = in.readInt();
                int pages = in.readInt();
                boolean binding = in.readBoolean();
                String genre = in.readUTF();
                double price = in.readDouble();
                books.add(new Book(author, title, year, pages, binding, genre, price));
            }
        }
    }

    public List<Book> findBookByNameOrAuthor(String query) {
        String q = query.toLowerCase();
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.author().toLowerCase().contains(q)
                    || b.title().toLowerCase().contains(q)) {
                result.add(b);
            }
        }
        return result;
    }

    public int size() {
        return books.size();
    }
}