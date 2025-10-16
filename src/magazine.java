public class magazine extends item {
    private int issueNumber;
    private String frequency;

    public magazine(String title, String author, int year, int issueNumber, String frequency) {
        super(title, author, year);
        setIssueNumber(issueNumber);
        setFrequency(frequency);
    }

    public int getIssueNumber() { return issueNumber; }
    public String getFrequency() { return frequency; }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber <= 0) {
            throw new IllegalArgumentException("Номер выпуска должен быть положительным");
        }
        this.issueNumber = issueNumber;
    }

    public void setFrequency(String frequency) {
        if (frequency == null || frequency.isEmpty()) {
            throw new IllegalArgumentException("Частота не может быть пустой");
        }
        this.frequency = frequency;
    }

    @Override
    public String toString() {
        return super.toString() + ", Выпуск №" + issueNumber + ", Частота: " + frequency;
    }
}
