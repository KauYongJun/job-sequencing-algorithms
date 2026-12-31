import application.*;
import java.util.*;

/**
 * Checks the four algorithms against each other. It needs no extra library:
 *
 *   javac -d bin src/application/*.java test/AlgorithmChecks.java
 *   java -cp bin AlgorithmChecks
 */
public class AlgorithmChecks {
	private static boolean allRight = true;

	public static void main(String[] args) {
		// 1. The five jobs of data/jobs-small.txt. The best total is 142.
		List<Job> five = new FileJobProvider("data/jobs-small.txt").getJobs();
		for (JobSequenceAlgorithm algorithm : allFour()) {
			check("5 jobs, " + algorithm.getName(), profit(algorithm.solve(five)) == 142);
		}

		// 2. 50 jobs. Backtracking would need days.
		List<Job> fifty = new FileJobProvider("data/jobs-50.txt").getJobs();
		for (JobSequenceAlgorithm algorithm : allFour().subList(0, 3)) {
			check("50 jobs, " + algorithm.getName(), same(profit(algorithm.solve(fifty)), 9101.28));
		}

		// 3. Random lists of 1 to 8 jobs. All four must earn the same.
		Random random = new Random(1);
		int wrong = 0;
		for (int i = 0; i < 5000; i++) {
			RandomJobProvider provider = new RandomJobProvider(1 + random.nextInt(8));
			provider.setDeadlineRange(1, 1 + random.nextInt(8));
			provider.setProfitRange(1, 100);
			List<Job> jobs = provider.getJobs();
			double greedy = profit(new GreedyAlgorithms().solve(jobs));
			for (JobSequenceAlgorithm algorithm : allFour()) {
				List<Job> plan = algorithm.solve(jobs);
				if (!same(profit(plan), greedy) || !isAllowed(plan, jobs)) {
					wrong++;
				}
			}
		}
		check("5,000 random lists, all four the same", wrong == 0);

		System.out.println(allRight ? "Everything passed." : "Something is wrong.");
		System.exit(allRight ? 0 : 1); // so that a script can notice it too
	}

	private static List<JobSequenceAlgorithm> allFour() {
		return List.of(new GreedyAlgorithms(), new BranchAndBoundAlgorithm(), new DynamicProgrammingAlgorithm(),
				new BacktrackingAlgorithm());
	}

	private static double profit(List<Job> plan) {
		double total = 0;
		for (Job job : plan) {
			if (job != null) {
				total += job.getProfit();
			}
		}
		return total;
	}

	/** Every job is from the list, is there once, and is done by its deadline. */
	private static boolean isAllowed(List<Job> plan, List<Job> jobs) {
		Set<Job> seen = new HashSet<>();
		for (int i = 0; i < plan.size(); i++) {
			Job job = plan.get(i);
			if (job != null && (!jobs.contains(job) || !seen.add(job) || i + 1 > job.getDeadline())) {
				return false;
			}
		}
		return true;
	}

	// Adding doubles in another order can change the last digits.
	private static boolean same(double a, double b) {
		return Math.abs(a - b) < 0.001;
	}

	private static void check(String name, boolean right) {
		System.out.println((right ? "ok      " : "WRONG   ") + name);
		allRight = allRight && right;
	}
}
