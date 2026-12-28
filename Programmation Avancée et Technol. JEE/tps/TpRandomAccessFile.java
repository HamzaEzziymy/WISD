import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class TpRandomAccessFile {
    public static void main(String [] args) throws IOException{
        File ch = new File(".", "fiche.txt");
        RandomAccessFile fiche = new RandomAccessFile(ch, "rw");
        int nb;
        for(int i = 0; i < 10; i++){
            fiche.writeInt(i*i);
        }
        fiche.seek(8);
        fiche.writeInt(100);
        fiche.seek(0);
        for(int i = 0; i<10 ; i++){
            nb = fiche.readInt();
            System.out.println(nb);
        }
    }
}