package project5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Scanner;

/**
    * The class where we run the simulation of the BinaryTreeMaze.
    * Reads a maze using input, splitting the input into quantifiable values,
        constructing the maze with these values, and find all the paths the hero can take to reach the end.
    * 
    * @author Akiva Okumoto Forrester

**/
public class BinaryTreeMaze {
    /**
     * Where the main method runs.
     * @param args takes the command line arguement the input file name
    **/
    public static void main(String[] args) {
        //Make sure that 
        if (args.length < 1) {
            System.err.println("Error, program expects an proper input");
            System.exit(1);
        }

        //Stores the file input
        File input = new File(args[0]);

        //Checks if the file exists
        if (!input.exists()) {
            System.err.println("Error: the file " + input.getAbsolutePath() + " does not exist.");
            System.exit(1);
        }

        //Creates a new maze by breaking down what is contained within the file
        Maze maze = new Maze();
        loadMaze(maze, input);

        //If the maze is empty simply exit
        if (maze.isEmpty()) {
            System.err.println("Maze does not contain any nodes.");
            System.exit(1);
        }

        //Store the paths found from the maze algorithm
        List<String> paths = maze.findPaths();

        //Visualize the paths found
        for (String path : paths) {
            System.out.println(path);
        }
    }

    /**
     * It will construct a targeted maze using a file
     * @param maze the maze which we want to construct
     * @param file the file which we decipher
    **/
    public static void loadMaze(Maze maze, File file) {
        Scanner scanner = null;

        //We use try catch to make sure no exceptions are detected
        try {
            //Create scanner
            scanner = new Scanner(file);

            //Loop through each line and split it to a label and lifepoints
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] values = line.split("\\s+");
                if (values.length < 2) {
                    continue;
                }

                //Detect any errors in how the numbers are formatted
                try {
                    String label = values[0];
                    int lifePoints = Integer.parseInt(values[1]);
                    //Make a new node with the label and lifepoints
                    maze.addNode(label, lifePoints);
                } catch (NumberFormatException e) {
                    System.err.println("You need to put a proper integer format");
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: the file " + file.getAbsolutePath() + " does not exist.");
        } finally {
            if (scanner != null) {
                //Close the scanner once it's done
                scanner.close();
            }
        }
    }
}


