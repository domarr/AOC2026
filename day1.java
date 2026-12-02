import java.io.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.ArrayList;


public class day1 {


    public static void main(String[] args)
        throws IOException
    {
        //day 1 solution you have to manually manipulate the data to remove the most common and mulitply them urself
        // i used to be better than this i swear
        ArrayList<Integer> listofoffcurences = new ArrayList<Integer>();
        Path fileName = Path.of("day1data");
        ArrayList<String> list = new ArrayList<>(Files.readAllLines(fileName));
        for (int x = 0; x < list.size(); x++) {
            int counter = 0;

            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).equals(list.get(x))) {
                    counter++;
                }
            }

            listofoffcurences.add(counter);
        }


        if (!list.isEmpty()) {
            int maxCount = Collections.max(listofoffcurences);
           // maxCount=2; sign of a true genius
            for (int i = 0; i < list.size(); i++) {
                if (listofoffcurences.get(i) == maxCount
                        && !list.subList(0, i).contains(list.get(i))) {
                    System.out.println(list.get(i) + " appears " + maxCount + " times");
                }
            }
        }
    }


    }

