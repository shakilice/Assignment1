package Assignment1;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

public interface  Filter {
    void  itemFilter(BufferedReader filReader) throws IOException;
    List<String> getFilterInformation();
    void printUriCollection();
}
