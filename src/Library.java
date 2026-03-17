class Library {
    private String name;

    public Library(String name) {
        this.name = name;
    }

    //має доступ до поля 'name' зовнішнього класу
    public class Book {
        private String title;
        private String author;

        public Book(String title, String author) {
            this.title = title;
            this.author = author;
        }

        public String bookLabel() {
            return "Book: " + title + " by " + author + " (Library: " + name + ")";
        }
    }
}
