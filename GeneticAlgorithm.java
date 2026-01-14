
import java.util.ArrayList;
import java.util.Random;
public class GeneticAlgorithm {
	private int populationSize = 100;
    private double mutationRate = 0.05;
    private ArrayList<Individual> population;
    private RobotArm2D robot;
    private Random rand = new Random();
    public GeneticAlgorithm(RobotArm2D robot) {
        this.robot = robot;
        this.population = new ArrayList<>();
    }
    
    public void initializePopulation() {
        for (int i = 0; i < populationSize; i++) {
            population.add(new Individual(rand.nextDouble() * 2 * Math.PI, rand.nextDouble() * 2 * Math.PI));
        }
    }
    
    public Individual tournamentSelection() {
        int tournamentSize = 5;
        Individual best = null;
        for (int i = 0; i < tournamentSize; i++) {
            Individual randomInd = population.get(rand.nextInt(populationSize));
            if (best == null || randomInd.fitness < best.fitness) {
                best = randomInd;
            }
        }
        return best;
    }
    
    public void evolve(double targetX, double targetY) {
        ArrayList<Individual> nextGen = new ArrayList<>();
        
        
        nextGen.add(getBestIndividual());

        while (nextGen.size() < populationSize) {
            Individual p1 = tournamentSelection();
            Individual p2 = tournamentSelection();

            
            Individual offspring = arithmeticCrossover(p1, p2);
            
            
            mutate(offspring);
            
            nextGen.add(offspring);
        }
        population = nextGen;
        evaluateFitness(targetX, targetY);
    }
    
    private Individual arithmeticCrossover(Individual p1, Individual p2) {
        double alpha = rand.nextDouble(); 
        return new Individual(
            alpha * p1.theta1 + (1 - alpha) * p2.theta1,
            alpha * p1.theta2 + (1 - alpha) * p2.theta2
        );
    }

    private void mutate(Individual ind) {
        if (rand.nextDouble() < mutationRate) {
            ind.theta1 += (rand.nextGaussian() * 0.1); 
            ind.theta2 += (rand.nextGaussian() * 0.1);
        }
	}

	public void evaluateFitness(double tx, double ty) {
		for (Individual ind : population) {
			ind.fitness = robot.calculateError(tx, ty, ind.theta1, ind.theta2);
		}	
	}

	public Individual getBestIndividual() {
    	return population.stream().min((a, b) -> Double.compare(a.fitness, b.fitness)).get();
	}
}
