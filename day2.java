import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class day2 {
    public static void main(String[] args) throws IOException {
        //make list robot moves thru
        String map = "";
        for (int i = 0; i < 9999; i++) {
            map+=("roygbv");
        }
         Path fileName = Path.of("day2data");
         String instructions = Files.readString(fileName);
         int ans = 0;
         int currentpos = 0;
        for (int i = 0; i < instructions.length(); i++) {
            int move = currentpos + map.indexOf(instructions.substring(i)); // should get the number of steps i think
            ans += move + currentpos;
            currentpos = map.indexOf(instructions.substring(i));
            map.substring(currentpos);
               
        }
    }
}