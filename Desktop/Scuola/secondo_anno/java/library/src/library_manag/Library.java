package library_manag;
import java.io.Serializable;
import java.util.Vector;

public class Library implements Serializable{
    private String name;
    private String address;
    private String phone;
    private String email;
    private Vector<Book> books;
    

    public Library(){
        this.name = "";
        this.address = "";
        this.phone = "";
        this.email = "";
        this.books = new Vector<Book>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Vector<Book> getBooks() {
        return books;
    }

    public void setBooks(Vector<Book> books) {
        this.books = books;
    }

    public Vector<Author> getAuthors() {
        Vector<Author> authors = new Vector<Author>();
        for(Book book : this.books) {
            Author author = book.getAuthor();
            if(!authors.contains(author)) {
                authors.add(author);
            }
        }
        return authors;
    }

    public void addBook(Book book) {
        this.books.add(book);
    }

    public void removeBook(int index) {
        this.books.remove(index);
    }

    public int getBookCount() {
        return this.books.size();
    }


    public void modifyBook(int index, Book newBook) {
        this.books.set(index, newBook);
    }

}