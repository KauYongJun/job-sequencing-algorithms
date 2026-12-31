package application;
import java.util.*;
public interface JobSequenceAlgorithm {
	public String getName();

	/** Index 0 is slot 1. A slot that no job uses is null. */
	public List<Job> solve(List<Job> jobList);
}
