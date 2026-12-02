import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class day2 {
    public static void main(String[] args) throws IOException {
        //make list robot moves thru
        String map = "";
        for (int i = 0; i < 999; i++) {
            map+=("roygbv");
        }
         Path fileName = Path.of("day2data");
         String instructions = Files.readString(fileName);
         int ans = 0;
         int currentpos = 0;
        for (int i = 0; i < instructions.length(); i++) {
            map.indexOf(instructions.substring(i)); // should get the number of steps i think
            //compare current pos to how far it moved add that to ans
        }
    }
}