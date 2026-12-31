package application;
import java.util.Comparator;
public class JobComparator  implements Comparator<Job>{
	@Override
	public int compare(Job j1, Job j2) {
		if (j1.getDeadline() != j2.getDeadline()) {
			return Integer.compare(j1.getDeadline(), j2.getDeadline());
		}
		return Double.compare(j2.getProfit(), j1.getProfit());
	}

}
