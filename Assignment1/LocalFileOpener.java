package Assignment1;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class LocalFileOpener implements FileOpneable{

    @Override
    public BufferedReader openFile(String path) {
        Path filePath = Paths.get(path);
        BufferedReader fileReader = null;
        try{
            fileReader = Files.newBufferedReader(filePath);
        }
        catch(Exception e){
            System.out.println(e);
        }
        return fileReader;
    }
    
}
