public class book extends item {
    private int pageCount;
    private String genre;

    public book(String title, String author, int year, int pageCount, String genre) {
        super(title, author, year);
        setPageCount(pageCount);
        setGenre(genre);
    }

    public int getPageCount() { return pageCount; }
    public String getGenre() { return genre; }

    public void setPageCount(int pageCount) {
        if (pageCount <= 0) {
            throw new IllegalArgumentException("Количество страниц должно быть положительным");
        }
        this.pageCount = pageCount;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.isEmpty()) {
            throw new IllegalArgumentException("Жанр не может быть пустым");
        }
        this.genre = genre;
    }

    @Override
    public String toString() {
        return super.toString() + ", Страниц: " + pageCount + ", Жанр: " + genre;
    }
}
