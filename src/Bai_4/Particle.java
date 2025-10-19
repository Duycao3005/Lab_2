package Bai_4;

import java.util.Random;

public class Particle {
    int x, y;
    Direction direction;
    static Random rand = new Random();

    public Particle(int width, int height) {
        this.x = rand.nextInt(width);
        this.y = rand.nextInt(height);
        this.direction = Direction.values()[rand.nextInt(Direction.values().length)];
    }

    public void move() {
        switch (direction) {
            case NORTH -> y -= 1;
            case NORTH_EAST -> { y -= 1; x += 1; }
            case EAST -> x += 1;
            case SOUTH_EAST -> { y += 1; x += 1; }
            case SOUTH -> y += 1;
            case SOUTH_WEST -> { y += 1; x -= 1; }
            case WEST -> x -= 1;
            case NORTH_WEST -> { y -= 1; x -= 1; }
        }
    }

    public boolean isAtSamePosition(Particle other) {
        return this.x == other.x && this.y == other.y;
    }
}
