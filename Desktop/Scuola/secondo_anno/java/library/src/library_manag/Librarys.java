package library_manag;
import java.io.Serializable;
import java.util.Vector;

public class Librarys implements Serializable {
    private Vector<Library> librarys;  
    private int idCounter = 0;  

    public Librarys() {
        this.librarys = new Vector<Library>();
        this.idCounter = 0;
    }

    public Vector<Library> getLibrarys() {
        return librarys;
    }

    public void setLibrarys(Vector<Library> librarys) {
        this.librarys = librarys;
    }

    public void addLibrary(Library library) {
        this.librarys.add(library);
        idCounter++;
    }

    public void removeLibrary(Library library) {
        this.librarys.remove(library);
    }

    public Library getLibrary(int index) {
        return this.librarys.get(index);
    }

    public int getLibraryCount() {
        return this.librarys.size();
    }
}
