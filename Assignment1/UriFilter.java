package Assignment1;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UriFilter implements Filter{
    private List<String> uriCollection  = new ArrayList<>();
    @Override
    public void itemFilter(BufferedReader fileReader) throws IOException {
        String uri;
        Pattern pattern = Pattern.compile("URI");
        while((uri=fileReader.readLine())!=null){
            Matcher matchingString = pattern.matcher(uri);
            if(!matchingString.find()){
                continue;
            }
            uriCollection.add(uri);
        }
        fileReader.close();
    }
    public void printUriCollection(){
        for(String uri : uriCollection){
            System.out.println(uri);
        }
    }
    @Override
    public List<String> getFilterInformation() {
        return uriCollection;
    }
    
}
