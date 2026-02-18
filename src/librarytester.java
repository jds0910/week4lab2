public class librarytester {
    static void main(String[] args) {
        librarybook book1 = new librarybook();
        book1.setAuthor("Abdulla Qahhor");
        book1.setBooktitle("I dont know his books");
        book1.setPages(600);
        System.out.println(book1.getAuthor());
        System.out.println(book1.getPages());
        System.out.println(book1.isThick());
//book2 with invalid value
        librarybook book2 = new librarybook();
        book2.setBooktitle("I dont know his books");
        book2.setPages(-600);
        System.out.println(book2.getAuthor());
        System.out.println(book2.getPages());
        System.out.println(book2.isThick());

    }
}
