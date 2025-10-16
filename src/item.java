public class item {
    private String title;
    private String author;
    private int year;
    private boolean available;

    public item(String title, String author, int year) {
        setTitle(title);
        setAuthor(author);
        setYear(year);
        this.available = true;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public boolean isAvailable() { return available; }

    public void setTitle(String title) {
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        this.title = title;
    }

    public void setAuthor(String author) {
        if (author == null || author.isEmpty()) {
            throw new IllegalArgumentException("Автор не может быть пустым");
        }
        this.author = author;
    }

    public void setYear(int year) {
        if (year < 0) {
            throw new IllegalArgumentException("Год не может быть отрицательным");
        }
        this.year = year;
    }

    public void borrowItem() {
        if (available) {
            available = false;
            System.out.println(title + " взят.");
        } else {
            System.out.println(title + " уже недоступен.");
        }
    }

    public void returnItem() {
        if (!available) {
            available = true;
            System.out.println(title + " возвращен.");
        } else {
            System.out.println(title + " уже доступен.");
        }
    }

    @Override
    public String toString() {
        return "Название: " + title +
                ", Автор: " + author +
                ", Год: " + year +
                ", Доступен: " + (available ? "Да" : "Нет");
    }
}
