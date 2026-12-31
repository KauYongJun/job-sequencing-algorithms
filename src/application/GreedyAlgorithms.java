package application;

import java.util.*;

//https://www.tutorialspoint.com/data_structures_algorithms/job_sequencing_with_deadline.htm

public class GreedyAlgorithms extends BaseAlgorithm {

	@Override
	public String getName() {
		return ("Greedy Algorithm");
	}

	@Override
	public List<Job> solve(List<Job> jobList) {
		List<Job> jobListCopy = new ArrayList<Job>(jobList);

		// Step1: Find the maximum deadline value from the input set of jobs.
		int maxDeadline = getMaxDeadline(jobListCopy);

		// Step2: Once, the deadline is decided, arrange the jobs in descending order of
		// their profits.
		Collections.sort(jobListCopy);

		// Step3 − For each job in the sorted order, find the latest available time slot
		// that is less than or equal to its deadline and assign the job to that slot.
		Job[] schedule = new Job[maxDeadline];
		boolean[] isSlotFilled = new boolean[maxDeadline];
		for (Job job : jobListCopy) {
			for (int i = job.getDeadline() - 1; i >= 0; i--) {
				if (!isSlotFilled[i]) {
					isSlotFilled[i] = true;
					schedule[i] = job;
					break;
				}
			}
		}

		return toSlotList(schedule);
	}
}
