package application;
import java.util.*;

public class RandomJobProvider implements JobProvider{
	private int numbersOfJobs;
	private int maximumDeadline;
	private int minimumDeadline;
	private double maximumProfit;
	private double minimumProfit;
	
	public RandomJobProvider(int numbersOfJobs){
		this.numbersOfJobs=numbersOfJobs;
	}
	
	public boolean setDeadlineRange(int min, int max) {
		if(min<1 || min>max || max>MAX_DEADLINE) {
			return false;
		}
		this.minimumDeadline = min;
		this.maximumDeadline = max;
		return true;
	}
	
	public boolean setProfitRange(double min, double max) {
		// Written this way round, NaN is refused too: every comparison with NaN is false
		if(!(min>=0 && min<max) || Double.isInfinite(max)) {
			return false;
		}
		this.minimumProfit = min;
		this.maximumProfit = max;
		return true;
	}
	
	@Override
	public List<Job> getJobs(){
		List<Job> jobs = new ArrayList<Job>();
		Random rand = new Random();
		for(int i =0; i< numbersOfJobs; i++) {
			int deadline = rand.nextInt(minimumDeadline,maximumDeadline+1); 
			double profit = rand.nextDouble(minimumProfit,maximumProfit);
			jobs.add(new Job("Job_" + i, deadline,profit));
		}
		return jobs;
	}
}
