
public class Book {
    private String title;
    private int pages;
    private boolean borrowed;

    public Book() {
        this("Unknown", 1, false);
    }

    public Book(String title, int pages, boolean borrowed) {
        this.setTitle(title);
        this.setPages(pages);
        this.setBorrowed(borrowed);
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPages() {
        return this.pages;
    }

    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            this.pages = 1;
        }
    }

    public boolean isBorrowed() {
        return this.borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    public int readingMinutes() {
        return this.pages * 2;
    }

    public void borrow() {
        this.borrowed = true;
    }
}