public class librarybook{
    private String booktitle = "Unkown", author = "Unkown";
    private int pages = 1;
    public void setBooktitle(String booktitle) {
        this.booktitle = booktitle;
    }
    public String getBooktitle() {
        return this.booktitle;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public String getAuthor() {
        return this.author;
    }
    public void setPages(int pages) {
        if( pages > 0) {
            this.pages = pages;
        }
        else {
            this.pages = 1;
        }

    }
    public int getPages() {
        return this.pages;
    }
    public boolean isThick() {
        return this.pages > 500;
    }

//    public librarybook() {
//
//    }
}