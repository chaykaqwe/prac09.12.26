List<Book> readBooks(Path path) throws IOException {
    List<Book> books = new ArrayList<>();
    try (DataInputStream in = new DataInputStream(
            new BufferedInputStream(Files.newInputStream(path)))) {
        int count = in.readInt();               // 30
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
    return books;
}

List<Book> findBooks(List<Book> books, String query) {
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

void main() {
    List<Book> books;
    try {
        books = readBooks(Path.of("data", "books.bin"));
    } catch (IOException e) {
        System.err.println("Ошибка чтения файла: " + e.getMessage());
        return;
    }

    Scanner sc = new Scanner(System.in);
    System.out.print("Введите автора или название: ");
    String query = sc.nextLine().trim();

    List<Book> found = findBooks(books, query);
    if (found.isEmpty()) {
        System.out.println("Ничего не найдено");
    } else {
        found.forEach(System.out::println);
    }
}