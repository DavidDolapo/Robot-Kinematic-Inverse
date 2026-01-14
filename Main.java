
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RobotArm2D arm = new RobotArm2D();
        GeneticAlgorithm ga = new GeneticAlgorithm(arm);

        System.out.print("Enter Target X: ");
        double tx = sc.nextDouble();
        System.out.print("Enter Target Y: ");
        double ty = sc.nextDouble();

        ga.initializePopulation();
        ga.evaluateFitness(tx, ty);

        int generation = 0;
        Individual best;

        // Requirement 6: Loop until error < 0.01
        do {
            ga.evolve(tx, ty);
            best = ga.getBestIndividual();
            double[] pos = arm.forwardKinematics(best.theta1, best.theta2);

            System.out.printf("Gen %d | Error: %.4f | Angles: (%.2f, %.2f) | Pos: (%.2f, %.2f)%n",
                    generation, best.fitness, best.theta1, best.theta2, pos[0], pos[1]);
            
            generation++;
            if(generation > 2000) break; // Safety break
        }while (best.fitness > 0.01);

        System.out.println("\nTarget reached!");
    }
}
