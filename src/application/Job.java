package application;

public class Job implements Comparable<Job> {
	private String id;
	private int deadline;
	private double profit;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public int getDeadline() {
		return deadline;
	}

	public void setDeadline(int deadline) {
		this.deadline = deadline;
	}

	public double getProfit() {
		return profit;
	}

	public void setProfit(double profit) {
		this.profit = profit;
	}

	public Job(String id, int deadline, double profit) {
		super();
		this.id = id;
		this.deadline = deadline;
		this.profit = profit;
	}

	@Override
	public String toString() {
		return String.format("%-10s %-15d %-10.2f", id, deadline, profit);
	}

	@Override
	public int compareTo(Job job) {
		return Double.compare(job.profit, this.profit);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Job job = (Job) obj;
		return this.id.equals(job.id) && this.deadline == job.deadline && Double.compare(this.profit, job.profit) == 0;
	}

	@Override
	public int hashCode() {
		int result = id.hashCode();
		result = 31 * result + deadline;
		result = 31 * result + Double.hashCode(profit);
		return result;
	}

}
