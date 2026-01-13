package project5;

import java.util.ArrayList;
import java.util.List;

/**
 * This class represents the maze as a BST made from MazeNodes
 * The maze calculates all the paths from the root to the leaves at the lowest level
    where the hero doesn't run out of life points.
 * Valid paths are ones where the path reaches a leaf lowest level
     where the hero maintains at least 1 life point
 *
 * Uses DFS with backtracking to find all the paths.
 * @author Akiva Okumoto Forrester
**/

public class Maze extends BST<MazeNode> {
    /**
     * The constructor for Maze
     * Makes a empty maze by using the constructor from its parent BST
    **/
    public Maze() {
        super();
    }

    /**
     * Adds a new MazeNode to the Maze with label and life points.
     * 
     * @param label the label for the MazeNode added
     * @param lifePoints the life points for the MazeNode added
    **/
    public void addNode(String label, int lifePoints) {
        MazeNode node = new MazeNode(label, lifePoints);
        this.add(node);
    }

    /**
     * Finds all the valid paths from the root to leaves at the lowest level
        where hero has {@code lifePoints} >= 1
     * Uses DFS with backtracking to find all paths and are returned in a list of 
        strings of MazeNode labels taken to go to the end.
     * 
     * @return a list of strings each showing a valid path
    **/
    public List<String> findPaths() {
        List<String> allPaths = new ArrayList<>();

        //Check if the {@code Made} is empty
        if (this.isEmpty()) {
            return allPaths;
        }

        //Start at root and the lowest level
        BSTNode root = this.root();
        int lowestLevel = this.height();

        List<String> path = new ArrayList<>();
        Hero hero = new Hero();

        //Explore all paths
        exploreNode(root, path, hero, 1, lowestLevel, allPaths);

        return allPaths;
    }

    /**
     * The actual recursive helper function which finds all paths using DFS with backtracking
     * It works by going down the Maze and going down the roots where the hero can get suffience life points
     * It backtracks by removing the node from the path and restoring the hero's health
     *
     * @param node the current node being explored
     * @param currentPath the path taken so far
     * @param hero the hero which we use to track how many life points they have
     * @param currentLevel the current depth in the Maze
     * @param lowestLevel the lowest level where we should check for its leaves
     * @param allPaths the list of all paths found so far
    **/
    public void exploreNode(BSTNode node, List<String> currentPath, Hero hero, int currentLevel, int lowestLevel, List<String> allPaths) {
        //if the node if null just exit
        if (node == null) {
            return;
        }    

        //Have lifePrevious so we can restore the original health the hero had
        MazeNode mazeNode = (MazeNode) node.data;
        int lifePrevious = hero.getLifePoints();

        //Visit the current node
        currentPath.add(mazeNode.getLabel());
        hero.addLifePoints(mazeNode.getLifePoints());

        boolean isLeaf = (node.left == null && node.right == null);

        //Check if the path is a valid exit
        if (currentLevel == lowestLevel && isLeaf) {
            if (hero.isAlive()) {
                allPaths.add(String.join(" ", currentPath));
            }
        } else if (hero.isAlive()) {
            //Explore its children as long as the hero lives
            exploreNode(node.left, currentPath, hero, currentLevel + 1, lowestLevel, allPaths);
            exploreNode(node.right, currentPath, hero, currentLevel + 1, lowestLevel, allPaths);
        }

        //Remove the current node and restore the hero's life points to backtrack
        currentPath.remove(currentPath.size() - 1);
        hero.setLifePoints(lifePrevious);
    }
}

