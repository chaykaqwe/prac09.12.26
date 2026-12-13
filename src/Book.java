import java.io.InputStream;
import java.nio.file.Path;

public record Book (
        String author,
        String title,
        int year,
        int pages,
        boolean binding,
        String genre,
        double price
){ }
