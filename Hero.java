package project5;

/**
 * Represents a hero traveling through the maze.
  * Tracks the hero's life points as they traverse the Maze
  * The hero can continue to explore as long as they have at least one health.
  *
  * @author Akiva Okumoto Forrester
**/
public class Hero {
    private int lifePoints;

    /**
     * Constructs a hero with 0 life points.
    **/
    public Hero() {
        this.lifePoints = 0;
    }
    /**
     * Constructs a hero with starting life points
    **/
    public Hero(int startLife) {
        this.lifePoints = startLife;
    }

    /**
     * Add {@code lifePoints} to the hero by the amount of points passed in
     *
     * @param points the number of life points the hero is given
    **/
    public void addLifePoints(int points) {
        this.lifePoints += points;
    }

    /**
     * Returns the hero's current life points
     *
     * @return the hero's life points;
    **/
    public int getLifePoints() {
        return lifePoints;
    }

    /**
     * Sets the hero's current life points to points
     *
     * @param points the number of life points the hero's life points is set to
    **/
    public void setLifePoints(int points) {
        this.lifePoints = points;
    }

    /**
     * A boolean method to check if the player has at least 1 health
     *
     * @return true if the life points are greater than equal to 1, otherwise false
    **/
    public boolean isAlive() {
        return lifePoints >= 1;
    }
}
