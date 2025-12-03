package by.gstu.ipprpo;

public class Main {
    public static void main(String[] args) {
        BookRepository repo = new BookRepository();
        repo.addSampleData();

        System.out.println("=== Book Collection Demo ===\n");

        System.out.println("1. All books:");
        repo.getAllBooks().forEach(System.out::println);

        System.out.println("\n2. Books by publisher 'АСТ':");
        repo.findBooksByPublisher("АСТ").forEach(System.out::println);

        System.out.println("\n3. Authors with 50+ publications:");
        repo.filterAuthorsByPublications(50).forEach(System.out::println);

        System.out.println("\n=== Demo completed ===");
    }
}