void main() {
    BookLibrary library;
    try {
        library = new BookLibrary(Path.of("data", "books.bin"));
    } catch (IOException e) {
        System.err.println("Ошибка чтения файла: " + e.getMessage());
        return;
    }

    Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);
    System.out.print("Введите автора или название: ");
    String query = sc.nextLine().trim();

    List<Book> found = library.findBookByNameOrAuthor(query);
    if (found.isEmpty()) {
        System.out.println("Ничего не найдено");
    } else {
        found.forEach(System.out::println);
    }
}