package library_manag;

import java.io.Serializable;

public class Author implements Serializable{
    private String name;
    private String surname;
    private String birthDate;
    private String nationality;
    private int book_count;
    
    public Author(){
        setName(MieFunzioni.leggiString("Enter author's name: "));
        setSurname(MieFunzioni.leggiString("Enter author's surname: "));
        setBirthDate(MieFunzioni.leggiString("Enter author's birth date: "));
        setNationality(MieFunzioni.leggiString("Enter author's nationality: "));
        this.book_count = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public int getBook_count() {
        return book_count;
    }

    public void setBook_count(int book_count) {
        this.book_count = book_count;
    }

    public void incrementBookCount() {
        this.book_count++;
    }

    public String toString(){
        return "Author: " + name + " " + surname + ", Birth Date: " + birthDate + ", Nationality: " + nationality + ", Books Written: " + book_count;
    }

}
