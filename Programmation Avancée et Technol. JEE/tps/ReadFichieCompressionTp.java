import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class ReadFichieCompressionTp {
     public static void main(String [] args) throws IOException{
    ZipInputStream archive = new ZipInputStream(new FileInputStream("readZip.zip"));
        ZipEntry fichier;
        while ((fichier = archive.getNextEntry()) != null) {
            Scanner lire = new Scanner(archive);
            System.out.println("Fichier : "+fichier.getName());
            while (lire.hasNextLine())
                System.out.println(lire.nextLine());
            archive.closeEntry();
        }
        archive.close();
     }
}
