package application;

import java.util.*;

//https://www.geeksforgeeks.org/dsa/solve-dynamic-programming-problem/
public class DynamicProgrammingAlgorithm extends BaseAlgorithm {

	@Override
	public String getName() {
		return "Dynamic Programming Algorithm";
	}

	@Override
	public List<Job> solve(List<Job> jobList) {
		if (jobList == null || jobList.isEmpty()) {
			return new ArrayList<>();
		}

		// Step 1: Sort jobs by deadline in ascending order
		List<Job> sortedJobs = new ArrayList<>(jobList);
		Collections.sort(sortedJobs, new JobComparator());

		int n = sortedJobs.size();
		int maxDeadline = getMaxDeadline(sortedJobs);

		// Initialize DP table and tracking matrix
		double[][] dp = new double[n + 1][maxDeadline + 1];
		boolean[][] keep = new boolean[n + 1][maxDeadline + 1];

		// Step 2: Build the DP table bottom-up
		for (int i = 1; i <= n; i++) {
			Job currentJob = sortedJobs.get(i - 1);
			for (int j = 1; j <= maxDeadline; j++) {

				// Option A: Skip the current job
				dp[i][j] = dp[i - 1][j];

				// Option B: Include the current job
				int timeSlot = Math.min(j, currentJob.getDeadline());
				double profitIfIncluded = dp[i - 1][timeSlot - 1] + currentJob.getProfit();

				if (timeSlot > 0 && profitIfIncluded > dp[i][j]) {
					dp[i][j] = profitIfIncluded;
					keep[i][j] = true;
				}
			}
		}

		// Step 3: Backtrack to find selected jobs
		List<Job> selectedJobs = new ArrayList<>();
		int time = maxDeadline;
		for (int i = n; i > 0; i--) {
			if (keep[i][time]) {
				Job currentJob = sortedJobs.get(i - 1);
				selectedJobs.add(currentJob);
				time = Math.min(time, currentJob.getDeadline()) - 1;
			}
		}

		// Step 4: Assign jobs to chronological time slots
		Job[] schedule = new Job[maxDeadline];
		boolean[] filled = new boolean[maxDeadline];

		for (Job job : selectedJobs) {
			for (int i = job.getDeadline() - 1; i >= 0; i--) {
				if (!filled[i]) {
					filled[i] = true;
					schedule[i] = job;
					break;
				}
			}
		}
		return toSlotList(schedule);
	}
}