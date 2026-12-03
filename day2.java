import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class day2 {
    public static void main(String[] args) throws IOException {
        
    }

    public void part1() throws IOException {
        String instructions = Files.readString(Path.of("day2data")).trim();

        int ans = 0;
        int currentPosition = 0;
        for (int i = 0; i < instructions.length(); i++) {
            char target = instructions.charAt(i);
            int move = 1;

            while ("roygbv".charAt((currentPosition + move) % 6) != target) {
                move++;
            }

            ans += move;
            currentPosition = (currentPosition + move) % 6;
        }

        System.out.println(ans);
    }
}