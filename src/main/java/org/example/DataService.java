package org.example;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;

public class DataService {

        // intentional bad indentation
    private List<String> data=new ArrayList<>();  // missing spaces around =

public void loadData(String path){
    try{
            BufferedReader reader=new BufferedReader(new FileReader(path));
        String line;
        while((line=reader.readLine())!=null){
            data.add(line);
        }
            reader.close();                      // resource not in try-with-resources
    }catch(IOException e){
        e.printStackTrace();                     // weak exception handling
    }
}

    public Map<Integer, List<String>> groupByLength() {
        return data.stream()
                .filter(s -> s != null && !s.isEmpty())
                .collect(Collectors.groupingBy(String::length));
    }

    public List<String> processData() {
        List<String> result = new ArrayList<>();
        for (String item : data) {                // for-each loop convertible to stream
            if (item != null && item.length() > 3) {
                result.add(item.toUpperCase());
            }
        }
        return result;
    }

    public String categorize(int value) {
        // old-style switch convertible to enhanced switch (Java 21)
        switch (value) {
            case 1:
                return "LOW";
            case 2:
                return "MEDIUM";
            case 3:
                return "HIGH";
            default:
                return "UNKNOWN";
        }
    }

    public void riskyOperation() throws IOException {
        throw new IOException("Something went wrong");
    }
}
