package application;

import java.util.*;

//https://medium.com/@23bt04021/branch-and-bound-in-job-scheduling-optimizing-completion-time-998e8717679b
public class BranchAndBoundAlgorithm extends BaseAlgorithm {

	private double maxProfit = 0;
	private List<Job> selectedJobs = new ArrayList<Job>();

	@Override
	public String getName() {
		return ("Branch and Bound Algorithm");
	}

	@Override
	public List<Job> solve(List<Job> jobList) {
		List<Job> jobListCopy = new ArrayList<Job>(jobList);
		this.maxProfit = -1; // so a schedule that earns 0 is saved too
		this.selectedJobs = new ArrayList<Job>();

		Collections.sort(jobListCopy);

		// Step1: Find the maximum deadline value from the input set of jobs.
		int maxDeadline = getMaxDeadline(jobListCopy);

		// Compute remaining profits from each index to avoid recalculation at every
		// node
		double[] remainingProfits = new double[jobListCopy.size() + 1];
		for (int i = jobListCopy.size() - 1; i >= 0; i--) {
			remainingProfits[i] = remainingProfits[i + 1] + jobListCopy.get(i).getProfit();
		}

		findBestJob(jobListCopy, 0, new Job[maxDeadline], maxDeadline, 0, remainingProfits);

		return selectedJobs;
	}

	private void findBestJob(List<Job> jobList, int index, Job[] schedule, int freeSlots, double currentProfit,
			double[] remainingProfits) {

		// Base case: considering all jobs
		if (index == jobList.size()) {
			if (currentProfit > maxProfit) {
				maxProfit = currentProfit;
				selectedJobs = toSlotList(schedule);
			}
			return;
		}

		// Bounding Check: at best, the next jobs fill all the free slots. The list is
		// sorted by profit, so the next ones are also the best ones that are left.
		int end = Math.min(index + freeSlots, jobList.size());
		double remainingPossible = remainingProfits[index] - remainingProfits[end];

		// Pruning: If currentProfit + remainingPossible cannot beat maxProfit, stop
		// this method
		if (currentProfit + remainingPossible <= maxProfit)
			return;

		Job job = jobList.get(index);

		// Branch 1: Try to include the job
		for (int i = job.getDeadline() - 1; i >= 0; i--) {
			if (schedule[i] == null) {
				schedule[i] = job;
				findBestJob(jobList, index + 1, schedule, freeSlots - 1, currentProfit + job.getProfit(),
						remainingProfits);
				// Backtrack
				schedule[i] = null;
				break;
			}
		}

		// Branch 2: Try to exclude the job
		findBestJob(jobList, index + 1, schedule, freeSlots, currentProfit, remainingProfits);
	}
}
