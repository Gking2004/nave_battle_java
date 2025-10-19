package library_manag;
import java.io.*;

public class FileManag {
    private String nameFile;

    public FileManag(String nameFile) {
        this.nameFile = nameFile;
    }

    /**
     * Crea il file dei giocatori se non esiste e crea eventuali cartelle mancanti.
     *
     * @param nameFile percorso completo del file
     */
    public void createFile() {
        try {
            File file = new File(nameFile);
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            if (file.createNewFile()) {
                saveFile(new Librarys());
            }
        } catch (IOException e) {
            System.out.println("Errore nella creazione del file: " + e.getMessage());
        }
    }

    /**
     * Carica i dati dei giocatori da file.
     * Se il file non esiste, lo crea.
     *
     * @param nameFile percorso del file
     * @return oggetto Players contenente i giocatori
     */
    public Librarys downloadFile() {
        Librarys librarys = null;
        try {
            FileInputStream f = new FileInputStream(nameFile);
            ObjectInputStream fIN = new ObjectInputStream(f);
            librarys = (Librarys) fIN.readObject();
            fIN.close();
            f.close();
        } catch (FileNotFoundException e) {
            createFile();
            return downloadFile();
        } catch (Exception e) {
            System.out.println("Errore nel caricamento: " + e.getMessage());
        }
        return librarys;
    }

    /**
     * Salva i dati dei giocatori nel file.
     *
     * @param nameFile percorso del file
     * @param librarys oggetto Librarys da salvare
     */
    public  void saveFile(Librarys librarys) {
        try {
            FileOutputStream f = new FileOutputStream(nameFile);
            ObjectOutputStream fOUT = new ObjectOutputStream(f);
            fOUT.writeObject(librarys);
            fOUT.flush();
            fOUT.close();
            f.close();
        } catch (Exception e) {
            System.out.println("Errore nel salvataggio: " + e.getMessage());
        }
    }
}
