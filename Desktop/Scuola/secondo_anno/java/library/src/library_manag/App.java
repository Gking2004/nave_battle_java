package library_manag;

import java.io.File;

public class App {
    private static final String nameFile = "data" + File.separator + "librarys.dat";
    private static final String menuModifyLibrary= """
            1. Modify Name
            2. Modify Address
            3. Modify Phone
            4. Modify Email
            5. Back to Main Menu
            """;
    private static final String menuLibrary= """
            1. Add Book
            2. Remove Book
            3. List Books
            4. Modify Book
            5. Modify Library
            6. Exit
            """;
    private static final String menuModify= """
            1. Modify Title
            2. Modify Author
            3. Modify ISBN
            4. Modify Publication Year
            5. Modify Publisher
            6. Modify Pages
            7. Modify Genre
            8. Back to Main Menu
            """;

    
    public App() {
    }

    public void run() {
        System.out.println("Library Management Application is running.");
        FileManag fm = new FileManag(nameFile);
        // Carica il file o creane uno nuovo
        Librarys myLibrary = fm.downloadFile();
        if(myLibrary.getLibraryCount() == 0){
            Library newLibrary = new Library();
            System.out.println("No libraries found. Please create a new library.");
            String libraryName = MieFunzioni.leggiString("Enter library name: ");
            String libraryAddress = MieFunzioni.leggiString("Enter library address: ");
            String libraryPhone = MieFunzioni.leggiString("Enter library phone: ");
            String libraryEmail = MieFunzioni.leggiString("Enter library email: ");
            newLibrary.setName(libraryName);
            newLibrary.setAddress(libraryAddress);
            newLibrary.setPhone(libraryPhone);
            newLibrary.setEmail(libraryEmail);
            myLibrary.addLibrary(newLibrary);
        }
        Library selectedLibrary = new Library();

        while(true){
            int i=0;
            System.out.println("Select a library:");
            System.out.println("-----------------");
            for(Library lib : myLibrary.getLibrarys()){
                i++;
                System.out.println(i+") Library: " + lib.getName());
            }
            System.out.println(i+1+") Create a new library");
            System.out.println("0) Exit");
            int selectedLibraryIndex = MieFunzioni.leggiIntero("Select a library: ") - 1;
            if (selectedLibraryIndex < -1 || selectedLibraryIndex >= myLibrary.getLibrarys().size()+1) {
                System.out.println("Invalid library selection.");
                continue;
            }else if(selectedLibraryIndex == myLibrary.getLibrarys().size()){
                // Crea una nuova library
                Library newLibrary = new Library();
                String libraryName = MieFunzioni.leggiString("Enter library name: ");
                String libraryAddress = MieFunzioni.leggiString("Enter library address: ");
                String libraryPhone = MieFunzioni.leggiString("Enter library phone: ");
                String libraryEmail = MieFunzioni.leggiString("Enter library email: ");
                newLibrary.setName(libraryName);
                newLibrary.setAddress(libraryAddress);
                newLibrary.setPhone(libraryPhone);
                newLibrary.setEmail(libraryEmail);
                myLibrary.addLibrary(newLibrary);
                selectedLibrary = newLibrary;
            } else if(selectedLibraryIndex == -1){
                MieFunzioni.stampa("Exiting the application.");
                MieFunzioni.stampa("Saving data...");
                fm.saveFile(myLibrary);
                MieFunzioni.goodbye();
                return;
        }else {
                selectedLibrary = myLibrary.getLibrarys().get(selectedLibraryIndex);
            }
        boolean exitApp = false;
        while (!exitApp){
            System.out.println(menuLibrary);
            int choice = MieFunzioni.leggiIntero("Select an option: ");
            MieFunzioni.clean();
            switch(choice){
                case 1:
                    // Aggiungi libro
                    Book newBook = new Book();
                    selectedLibrary.addBook(newBook);
                    break;
                case 2:
                    // Rimuovi libro
                    if(selectedLibrary.getBookCount() == 0){
                        System.out.println("No books available to remove.");
                        break;
                    }
                    for(int indexBookToRemove=0; indexBookToRemove<selectedLibrary.getBookCount(); indexBookToRemove++){
                        Book book = selectedLibrary.getBooks().get(indexBookToRemove);
                        System.out.println((indexBookToRemove+1)+") Title: " + book.getTitle() + ", Author: " + book.getAuthor().getName()+ " "+book.getAuthor().getSurname());
                    }
                    int bookIndex = MieFunzioni.leggiIntero("Select a book to remove: ") - 1;
                    if (bookIndex < 0 || bookIndex >= selectedLibrary.getBookCount()) {
                        System.out.println("Invalid book selection.");
                    } else {
                        selectedLibrary.removeBook(bookIndex);
                    }
                    break;
                case 3:
                    // Elenca libri
                    int indexBook=0;
                    for(Book book : selectedLibrary.getBooks()){
                        indexBook++;
                        System.out.println(indexBook+") Title: " + book.getTitle() + ", Author: " + book.getAuthor().getName()+ " "+book.getAuthor().getSurname());
                    }
                    int selectBookToView = MieFunzioni.leggiIntero("Select a book to view details (0 to return): ") - 1;
                    if(selectBookToView == -1){
                        break;
                    } else if (selectBookToView < 0 || selectBookToView >= selectedLibrary.getBookCount()) {
                        System.out.println("Invalid book selection.");
                    } else {
                        Book bookToView = selectedLibrary.getBooks().get(selectBookToView);
                        System.out.println(bookToView.toString());
                        System.out.println(bookToView.getAuthor().toString());
                    }
                    System.out.println("Press Enter to continue...");
                    new java.util.Scanner(System.in).nextLine();
                    break;
                case 4:
                    // Modifica libro
                    if(selectedLibrary.getBookCount() == 0){
                        System.out.println("No books available to modify.");
                        break;
                    }  
                    for(int indexBookToModify=0; indexBookToModify<selectedLibrary.getBookCount(); indexBookToModify++){
                        Book book = selectedLibrary.getBooks().get(indexBookToModify);
                        System.out.println((indexBookToModify+1)+") Title: " + book.getTitle() + ", Author: " + book.getAuthor().getName()+ " "+book.getAuthor().getSurname());
                    }
                    int modBookIndex = MieFunzioni.leggiIntero("Select a book to modify: ") - 1;
                    if (modBookIndex < 0 || modBookIndex >= selectedLibrary.getBookCount()) {
                        System.out.println("Invalid book selection.");
                    } else {
                        Book bookToModify = selectedLibrary.getBooks().get(modBookIndex);
                        System.out.println(menuModify);
                        int modChoice = MieFunzioni.leggiIntero("Select an option: ");
                        switch(modChoice){
                            case 1:
                                String newTitle = MieFunzioni.leggiString("Enter new title: ");
                                bookToModify.setTitle(newTitle);
                                break;
                            case 2:
                                int indexAuthor = 0;
                                System.out.println("If you want to select an existing author, choose from the list below:");
                                for(Author author : selectedLibrary.getAuthors()){
                                    indexAuthor++;
                                    System.out.println(indexAuthor+") Author: " + author.getName() + " " + author.getSurname());
                                }
                                System.out.println("Or enter 0 to create a new author.");
                                int authorChoice = MieFunzioni.leggiIntero("Select an author or enter 0 to create a new one: ");
                                if(authorChoice == 0){
                                    Author newAuthor = new Author();
                                    bookToModify.setAuthor(newAuthor);
                                } else if (authorChoice > 0 && authorChoice <= selectedLibrary.getAuthors().size()) {
                                    Author selectedAuthor = selectedLibrary.getAuthors().get(authorChoice - 1);
                                    bookToModify.setAuthor(selectedAuthor);
                                } else {
                                    System.out.println("Invalid author selection.");
                                }
                                break;
                            case 3:
                                String newIsbn = MieFunzioni.leggiString("Enter new ISBN: ");
                                bookToModify.setISBN(newIsbn);
                                break;
                            case 4:
                                String newPubYear = MieFunzioni.leggiString("Enter new publication year: ");
                                bookToModify.setPublicationDate(newPubYear);
                                break;
                            case 5:
                                String newPublisher = MieFunzioni.leggiString("Enter new publisher: ");
                                bookToModify.setPublisher(newPublisher);
                                break;
                            case 6:
                                String newPages = MieFunzioni.leggiString("Enter new pages: ");
                                bookToModify.setPages(newPages);
                                break;
                            case 7:
                                String newGenre = MieFunzioni.leggiString("Enter new genre: ");
                                bookToModify.setGenre(newGenre);
                                break;
                            case 8:
                                // Torna al menu principale
                                break;
                            default:
                                System.out.println("Invalid option. Returning to main menu.");
                        }
                    }
                    break;
                case 5:
                    // Modifica la biblioteca
                    System.out.println(menuModifyLibrary);
                    int modLibChoice = MieFunzioni.leggiIntero("Select an option: ");
                    switch(modLibChoice){
                        case 1:
                            String newName = MieFunzioni.leggiString("Enter new library name: ");
                            selectedLibrary.setName(newName);
                            break;
                        case 2:
                            String newAddress = MieFunzioni.leggiString("Enter new library address: ");
                            selectedLibrary.setAddress(newAddress);
                            break;
                        case 3:
                            String newPhone = MieFunzioni.leggiString("Enter new library phone: ");
                            selectedLibrary.setPhone(newPhone);
                            break;
                        case 4:
                            String newEmail = MieFunzioni.leggiString("Enter new library email: ");
                            selectedLibrary.setEmail(newEmail);
                            break;
                        case 5:
                            // Torna al menu principale
                            break;
                        default:
                            System.out.println("Invalid option. Returning to main menu.");
                    }
                    break;
                case 6:
                    // Esci dall'applicazione
                    exitApp = true;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
            MieFunzioni.attesa(2);
        }
    }
}
}
