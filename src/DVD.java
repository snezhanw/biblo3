public class DVD extends item {
    private int duration;
    private String director;

    public DVD(String title, String author, int year, int duration, String director) {
        super(title, author, year);
        setDuration(duration);
        setDirector(director);
    }

    public int getDuration() { return duration; }
    public String getDirector() { return director; }

    public void setDuration(int duration) {
        if (duration <= 0) {
            throw new IllegalArgumentException("Длительность должна быть положительной");
        }
        this.duration = duration;
    }

    public void setDirector(String director) {
        if (director == null || director.isEmpty()) {
            throw new IllegalArgumentException("Режиссер не может быть пустым");
        }
        this.director = director;
    }

    @Override
    public String toString() {
        return super.toString() + ", Длительность: " + duration + " мин, Режиссер: " + director;
    }
}
