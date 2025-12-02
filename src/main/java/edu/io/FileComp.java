package edu.io;

public class FileComp implements Component {
    private String name;
    private int depth;

    public FileComp(String name, int depth){
        this.name = name; this.depth = depth;
    }


    public void execute(){
        System.out.println();
        for(int i = 0; i < depth; i++){
            System.out.print("\t");
        }
        System.out.print(name);
    }
}
