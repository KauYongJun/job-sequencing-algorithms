package application;
import java.util.*;

public interface JobProvider {
	/** The algorithms make one slot for each unit of time, so a huge deadline would fill the memory. */
	int MAX_DEADLINE = 10000;

	List<Job> getJobs();
}
