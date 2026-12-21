package DSA_360.Day_01.ScannerMethods;

import javax.imageio.IIOException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReader_02 {
    public static void main(String[] args) throws IOException {
        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter your name: ");

        String name = br.readLine();

        System.out.println("Hello " + name);
    }
}


/*
int number = Integer.parseInt(br.readLine());

long number = Long.parseLong(br.readLine());
 */

/*
4. Scanner vs BufferedReader
Feature	Scanner	BufferedReader
Easy to learn	Yes	Moderate
Reads integers directly	Yes	Requires conversion
Reads strings	Yes	Yes
Large input performance	Generally slower	Generally faster
Parsing	Built-in	Manual
Best use	Small/simple input	Large input
 */