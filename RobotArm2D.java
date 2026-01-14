
public class RobotArm2D {
	private double L1 = 5.0;
	private double L2 = 5.0;
	
	public double[] forwardKinematics(double theta1, double theta2) {
		double x = L1 * Math.cos(theta1) + L2 * Math.cos(theta1 + theta2);
		double y = L1 * Math.sin(theta1) + L2*Math.sin(theta1 + theta2);
		return new double[] {x , y};
	}
	public double calculateError(double targetX, double targetY, double theta1, double theta2) {
		double [] currentPos = forwardKinematics(theta1,theta2);
		return Math.sqrt(Math.pow(targetX - currentPos[0],2) +Math.pow(targetY - currentPos[1], 2));
	}
}
