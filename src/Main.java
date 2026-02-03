import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Main {
    public static void main(String[] args)throws IOException {
        Path filePath = Paths.get("simple.txt");
        List<String> dataSimple = Arrays.asList("Не выходи из комнаты; считай, что тебя продуло.");
        Files.write(filePath, dataSimple , StandardOpenOption.CREATE);


        Path filePath2 = Paths.get("log.txt");
        List<String>dataLog = Arrays.asList("таким же, каким ты был, тем более — изувеченным?");
        Files.write(filePath2,dataLog,StandardOpenOption.APPEND,StandardOpenOption.CREATE);
    }
}
