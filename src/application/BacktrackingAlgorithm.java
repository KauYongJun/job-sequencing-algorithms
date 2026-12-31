package application;

import java.util.*;

//https://www.scribd.com/document/965472261/Document-28-1

public class BacktrackingAlgorithm extends BaseAlgorithm {

    private double maxProfit = 0;
    private List<Job> bestSequence = new ArrayList<>();

    @Override
    public String getName() {
        return "Backtracking Algorithm (Recursive DFS)";
    }

    @Override
    public List<Job> solve(List<Job> jobList) {
        // Reset result variables for each execution to ensure accuracy
        this.maxProfit = -1; // so a schedule that earns 0 is saved too
        this.bestSequence = new ArrayList<>();

        // Step 1: Identify the maximum deadline to determine the timeline boundary
        int maxDeadline = getMaxDeadline(jobList);
        Job[] schedule = new Job[maxDeadline];

        // Step 2: Begin recursive exploration starting from the first job in the list
        backtrack(jobList, 0, schedule, 0.0);

        return bestSequence;
    }


    private void backtrack(List<Job> jobList, int index, Job[] schedule, double currentProfit) {
        // Base Case: All jobs have been considered
        if (index == jobList.size()) {
            // If the current path yields a higher profit, update the global best
            if (currentProfit > maxProfit) {
                maxProfit = currentProfit;
                // Convert the fixed-size array into a clean list for output
                bestSequence = toSlotList(schedule); 
            }
            return;
        }

        Job job = jobList.get(index);

        // Branch A: Attempt to INCLUDE this job (explore all possible time slots)
        for (int i = job.getDeadline() - 1; i >= 0; i--) {
            // Check if the slot is within bounds and currently empty
            if (schedule[i] == null) {
                schedule[i] = job; // Make the choice (assignment)
                
                // Recursively move to the next job
                backtrack(jobList, index + 1, schedule, currentProfit + job.getProfit());
                
                // BACKTRACK: Remove the choice to explore other potential combinations
                schedule[i] = null; 
            }
        }

        // Branch B: EXCLUDE this job and move directly to the next one
        // This ensures the algorithm considers cases where skipping a job leaves room for a better one later
        backtrack(jobList, index + 1, schedule, currentProfit);
    }
}