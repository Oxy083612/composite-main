package edu.io;

import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        FileTree tree = new FileTree();
        Component root = tree.getTree(Path.of("src"), 0);

        root.execute();
        tree.getReport();
    }
}
