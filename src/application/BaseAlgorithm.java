package application;
import java.util.*;

public abstract class BaseAlgorithm implements JobSequenceAlgorithm{
	
	@Override
	public abstract String getName();
	
	@Override
	public abstract List<Job> solve(List<Job> jobList);
	
	protected int getMaxDeadline(List<Job> jobList) {
		if(jobList == null || jobList.isEmpty()) {
			return 0;			
		}
		int maxDeadline = jobList.get(0).getDeadline();
		for(Job job:jobList) {
			if(job.getDeadline()>maxDeadline) {
				maxDeadline =job.getDeadline();
			}
		}
		return maxDeadline;
	}
	
	// Copies the schedule, so later changes to the array do not affect the result.
	// Empty slots stay in the list as null to keep each job at its own slot.
	protected List<Job> toSlotList(Job [] schedule){
		return new ArrayList<>(Arrays.asList(schedule));
	}

}
