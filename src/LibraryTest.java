public class LibraryTest {
    public static void main(String[] args) {
        item book1 = new book("Гарри Поттер", "Дж. Роулинг", 1997, 500, "Фэнтези");
        item mag1 = new magazine("Forbes", "Редакция", 2025, 10, "Ежемесячно");
        item dvd1 = new DVD("Интерстеллар", "Кристофер Нолан", 2014, 169, "Кристофер Нолан");

        System.out.println(book1);пш
        System.out.println(mag1);
        System.out.println(dvd1);

        book1.borrowItem();
        book1.borrowItem();
        book1.returnItem();
    }
}
