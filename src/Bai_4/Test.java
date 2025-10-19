package Bai_4;

public class Test {
    public static void main(String[] args) {
        int width = 10;
        int height = 6;
        int initialParticles = 7;
        int steps = 3;

        Box box = new Box(width, height, initialParticles);
        System.out.println("Initial Box:");
        box.printBox();

        for (int i = 1; i <= steps; i++) {
            box = new Box(box);
            System.out.println("Step " + i + ":");
            box.printBox();
        }
    }
}

