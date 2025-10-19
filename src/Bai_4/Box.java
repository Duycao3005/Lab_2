package Bai_4;

import java.util.*;

public class Box {
    int width, height;
    List<Particle> particles;

    public Box(int width, int height, int count) {
        this.width = width;
        this.height = height;
        particles = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            particles.add(new Particle(width, height));
        }
    }

    public Box(Box previousBox) {
        this.width = previousBox.width;
        this.height = previousBox.height;
        this.particles = new ArrayList<>();
        for (Particle p : previousBox.particles) {
            Particle moved = new Particle(width, height);
            moved.x = p.x;
            moved.y = p.y;
            moved.direction = p.direction;
            moved.move();
            particles.add(moved);
        }
        checkCollisions();
    }

    private void checkCollisions() {
        Set<String> seen = new HashSet<>();
        for (Particle p : particles) {
            String key = p.x + "," + p.y;
            if (seen.contains(key)) {
                particles.add(new Particle(width, height));
                break;
            } else {
                seen.add(key);
            }
        }
    }

    public void printBox() {
        char[][] grid = new char[height][width];
        for (char[] row : grid) Arrays.fill(row, ' ');
        for (Particle p : particles) {
            if (p.x >= 0 && p.x < width && p.y >= 0 && p.y < height) {
                grid[p.y][p.x] = '*';
            }
        }

        System.out.println("+" + "-".repeat(width) + "+");
        for (int y = 0; y < height; y++) {
            System.out.print("|");
            for (int x = 0; x < width; x++) {
                System.out.print(grid[y][x]);
            }
            System.out.println("|");
        }
        System.out.println("+" + "-".repeat(width) + "+");
    }
}
