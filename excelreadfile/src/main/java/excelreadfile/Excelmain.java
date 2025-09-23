package excelreadfile;

import java.io.IOException;
public class Excelmain {
    public static void main(String[] args) throws IOException {
        
        // Print heading row
        String heading1 = Excelcode.readStringData(0, 0); // "Student Name"
        String heading2 = Excelcode.readStringData(0, 1); // "Student Age"
        System.out.println(heading1 + " | " + heading2);

        // Print student data
        for (int i = 1; i <= 4; i++) {  // loop from row 1 to 4
            String name = Excelcode.readStringData(i, 0);   // names
            String age  = Excelcode.readIntegerData(i, 1);  // ages
            System.out.println(name + " | " + age);
        }
    }
}



