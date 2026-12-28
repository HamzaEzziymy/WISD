import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class CompressionZipTp {
    public static void main(String [] args) throws IOException{
        ZipOutputStream archive = new ZipOutputStream(new
        FileOutputStream("archive.zip"));
        PrintWriter fichier= new PrintWriter(archive, true);
        archive.putNextEntry(new ZipEntry("Premier.txt"));
        fichier.println("Il s'agit juste");
        fichier.println("d'un premier texte");
        fichier.println("qui va être compressé.");
        archive.putNextEntry(new ZipEntry("Deuxieme.txt"));
        fichier.println("Le deuxième texte");
        fichier.println("est également compressé.");
        archive.close();
    }
}
