package assignment3;

import java.util.*;

public class Problem1_Recursion {

   
    static int calculateSize(Map<String, Object> directory) {
        int totalSize = 0;

        for (String key : directory.keySet()) {
            Object value = directory.get(key);

            if (value instanceof Integer) {
               
                totalSize += (Integer) value;
            } else {
            
                totalSize += calculateSize((Map<String, Object>) value);
            }
        }

        return totalSize;
    }

    public static void main(String[] args) {
    	Map<String, Object> project = new HashMap<>();

    	// src folder
    	Map<String, Object> src = new HashMap<>();
    	src.put("main.java", 100);
    	src.put("utils.java", 50);

    	// docs folder
    	Map<String, Object> docs = new HashMap<>();
    	docs.put("readme.txt", 10);

    	Map<String, Object> guides = new HashMap<>();
    	guides.put("setup.pdf", 200);

    	docs.put("guides", guides);

    	// combine all
    	project.put("src", src);
    	project.put("docs", docs);
    	project.put("config.xml", 20);

    	// call function
    	int total = calculateSize(project);

    	System.out.println("Total Size: " + total + " KB");

    }
}