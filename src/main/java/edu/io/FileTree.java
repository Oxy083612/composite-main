package edu.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class FileTree {
    private Map<String, Stats> extensionStats = new HashMap<>();

    public Component getTree(Path path, final int depth){
        try {
            if (Files.isDirectory(path)){
                DirectoryComp dir = new DirectoryComp(path.getFileName().toString(), depth);
                try (Stream<Path> stream = Files.list(path)) {
                    stream.forEach(childPath -> {
                        Component child = getTree(childPath, depth + 1);
                        dir.add(child);
                    });
                }
                return dir;
            } else {
                String name = path.getFileName().toString();

                Pattern p = Pattern.compile(".+\\.(.+)$");
                Matcher m = p.matcher(name);

                if(m.matches()){

                    if(!isTextFile(path)){
                        return new FileComp(name, depth);
                    }

                    String ext = m.group(1);
                    Stats tmp = extensionStats.get(ext);

                    if(tmp == null){
                        tmp = new Stats(1, countLines(path));
                        extensionStats.put(ext, tmp);
                    } else {
                        tmp = new Stats(tmp.fileCount + 1, tmp.rowCount + countLines(path));
                        System.out.println(tmp.rowCount);
                        extensionStats.replace(ext, tmp);
                    }
                }
                return new FileComp(name, depth);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void getReport(){
        System.out.println("\n\n");
        extensionStats.forEach((ext, stats) -> {
            System.out.println(ext + " -> files: " + stats.fileCount + ", rows: " + stats.rowCount);
        });
    }

    public boolean isTextFile(Path path){
        try {
            byte[] bytes = Files.readAllBytes(path);

            for (byte b : bytes) {
                int v = b & 0xFF;
                if (v < 0x09) return false;
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public long countLines(Path path){
        try (Stream<String> lines = Files.lines(path)) {
            return lines.count();
        } catch (IOException e) {
            return 0;
        }
    }
}
class Stats {

    int fileCount = 0;
    long rowCount = 0;

    public Stats(int fileCount, long rowCount){
        this.fileCount = fileCount;
        this.rowCount = rowCount;
    }
}
