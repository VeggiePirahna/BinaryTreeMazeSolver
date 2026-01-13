package project5;
import java.util.Objects;

/**
 * Represents a node within the maze which holds label and life points.
 *      --> Label shows the location
 *      --> Life points 
 * Nodes are compared using their labels.
 * This is used for the hero to know how many life points the hero gains in the specific point.
 * @author Akiva Okumoto Forrester
**/
public class MazeNode implements Comparable<MazeNode> {
    private String label;
    private int lifePoints;

    /**
     * Constructs a MazeNode with the specified label and life points.
     *
     * @param label the location indicator for the Maze
     * @param lifePoints the number of life points you get at this node
     * @throws IllegalArgumentException if label is null
    **/
    public MazeNode(String label, int lifePoints) {
        //Check if the label is null
        if (label == null) {
            throw new IllegalArgumentException("The label should not be null");
        }
        this.label = label;
        this.lifePoints = lifePoints;
    }

    /**
     * Returns the label of this MazeNode.
     *
     * @return the label of the MazeNode.
    **/
    public String getLabel() {
        return label;
    }

    /**
     * Returns the life points of this MazeNode.
     *
     * @return the life points of the MazeNode.
    **/
    public int getLifePoints() {
        return lifePoints;
    }

    /**
     * Compares the MazeNode to another through alphabetical order
     *
     * @param other the MazeNode we compare this MazeNode to
     * @return negative if its greater other, 
        positive if smaller than other, 
        0 when they are equal
    **/
    public int compareTo(MazeNode other) {
        return this.label.compareTo(other.getLabel());
    }

    /**
     * Check if the MazeNode is equal to another MazeNode
     * If the labels are the same they are equal
     * I know they aren't used anywhere but I wasn't sure if I would need it 
        so I made it just in case.
     * 
     * @param obj the object we compare for equality
     * @return true if the labels are equal, otherwise false
    **/
    public boolean equals(Object obj) {
        //Check if they are the same thing
        if (this == obj) {
            return true;
        }
        //Check for null and also if object is also a MazeNode
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof MazeNode)) {
            return false;
        }
        MazeNode other = (MazeNode) obj;
        return Objects.equals(this.label, other.label);
    }
}
