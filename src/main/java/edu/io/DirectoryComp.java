package edu.io;

import java.util.ArrayList;

public class DirectoryComp implements Component {
    private ArrayList<Component> children = new ArrayList<>();
    private String name;
    private int depth;

    public DirectoryComp(String name, int depth){
        this.name = name;
        this.depth = depth;
        if(depth == 0) {
            this.name = "root";
        }
    }

    public void add(Component comp){
        children.add(comp);
    }

    public void remove(Component comp){
        children.remove(comp);
    }

    public ArrayList<Component> getChildren(){
        return children;
    }

    public void execute(){
        System.out.println();
        for(int i = 0; i < depth; i++){
            System.out.print("\t");
        }
        System.out.print(name + "  - DIRECTORY - " + depth);
        for(Component p : children){
            p.execute();
        }
    }
}
