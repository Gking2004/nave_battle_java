package library_manag;

import java.io.Serializable;

public class Book implements Serializable{
    private String title;
    private Author author;
    private String publisher;
    private String publicationDate;
    private String ISBN;
    private String pages;
    private String genre="unknown";
    private static final long serialVersionUID = 1L;


    public Book(){
        setTitle(MieFunzioni.leggiString("Enter book title: "));
        setAuthor(new Author());
        setPublisher(MieFunzioni.leggiString("Enter book publisher: "));
        setPublicationDate(MieFunzioni.leggiString("Enter book publication year: "));
        setISBN(MieFunzioni.leggiString("Enter book ISBN: "));
        setPages(MieFunzioni.leggiString("Enter book pages: "));
        setGenre(MieFunzioni.leggiString("Enter book genre: "));
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
        author.incrementBookCount();
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(String publicationDate) {
        this.publicationDate = publicationDate;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String iSBN) {
        ISBN = iSBN;
    }

    public String getPages() {
        return pages;
    }

    public void setPages(String pages) {
        this.pages = pages;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String toString(){
        return "Title: " + title + ", Author: " + author.getName() + " " + author.getSurname() + ", Publisher: " + publisher + ", Publication Date: " + publicationDate + ", ISBN: " + ISBN + ", Pages: " + pages + ", Genre: " + genre;
    }

}
