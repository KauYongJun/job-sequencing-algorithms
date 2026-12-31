package application;

import java.util.*;
import java.io.*;

public class FileJobProvider implements JobProvider {
	private String filename;

	public FileJobProvider(String filename) {
		this.filename = filename;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	@Override
	public List<Job> getJobs() {
		List<Job> jobs = new ArrayList<Job>();
		ArrayList<String[]> linesRead = new ArrayList<String[]>();
		// The line of the file that each entry of linesRead came from
		ArrayList<Integer> lineNumbers = new ArrayList<Integer>();
		int lineNumber = 0;
		Set<String> usedIds = new HashSet<String>();

		try (Scanner inputStream = new Scanner(new File(filename))) {
			while (inputStream.hasNextLine()) {
				String singleLine = inputStream.nextLine();
				lineNumber++;
				// Skipping empty lines in text file
				if (singleLine.trim().isEmpty()) {
					continue;
				}
				String[] tokens = singleLine.trim().split("\\s+");
				linesRead.add(tokens);
				lineNumbers.add(lineNumber);
			}
		} catch (FileNotFoundException e) {
			System.out.println("Error opening the file " + filename);
			return jobs;
		}

		for (int i = 0; i < linesRead.size(); i++) {
			String[] strArray = linesRead.get(i);
			int line = lineNumbers.get(i);
			try {
				if (strArray.length < 3) {
					System.out.println("Missing data: " + Arrays.toString(strArray));
					System.out.println("Skipping these data on line " + line + ".");
					continue;
				} else if (strArray.length > 3) {
					System.out.println("Additional data: " + Arrays.toString(strArray));
					System.out.println("Skipping additional data on line " + line + ".");
					continue;
				}
				String id = strArray[0];
				int deadline = Integer.parseInt(strArray[1]);
				double profit = Double.parseDouble(strArray[2]);
				if(deadline<=0) {
					System.out.println("Invalid deadline (<=0): " + Arrays.toString(strArray));
					System.out.println("Skipping these data on line " + line + ".");
					continue;
				}
				if(deadline>MAX_DEADLINE) {
					System.out.println("Deadline above " + MAX_DEADLINE + ": " + Arrays.toString(strArray));
					System.out.println("Skipping these data on line " + line + ".");
					continue;
				}
				if(!(profit>=0) || Double.isInfinite(profit)) {
					System.out.println("Invalid profit: " + Arrays.toString(strArray));
					System.out.println("Skipping these data on line " + line + ".");
					continue;
				}
				// add() returns false when the ID is already in the set
				if(!usedIds.add(id)) {
					System.out.println("Job ID used twice: " + Arrays.toString(strArray));
					System.out.println("Skipping these data on line " + line + ".");
					continue;
				}
				jobs.add(new Job(id, deadline, profit));
			} catch (NumberFormatException e) {
				System.out.println("Invalid data type: " + Arrays.toString(strArray));
				System.out.println("Skipping these data on line " + line + ".");
			}
		}
		return jobs;
	}
}
