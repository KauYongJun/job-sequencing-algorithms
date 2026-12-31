package application;

import java.util.*;
import java.io.*;

/**
 * Main program for testing the Job Sequencing Problem.
 * 
 *	Program flow:
 * 	1.	User selects input source (read from file or generate randomly)
 * 	2.	User selects one of the 4 algorithms: Greedy, Branch and Bound, Dynamic Programming, or Backtracking.
 * 	3.	Program displays the original data set, selected jobs with slot numbers, unselected jobs, and the total profit.
 * 
 * 
 * 	After running the 3rd flow, user can:
 * 		1.	apply the other algorithm on the same data set.
 * 		2.	change the data set (read from another file or generate randomly).
 * 		3.	exit the program.
 */

public class Program {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int choice = 0;
		boolean exit = false;
		do {
			boolean validInput = false;
			JobProvider provider = null;
			do {
				System.out.println("Job Sequencing System");
				System.out.println("1. Read data from file");
				System.out.println("2. Generate random data");
				System.out.println("3. Exit program");
				System.out.print("\nEnter your selection (1 - 3):");
				if (scanner.hasNextInt()) {
					choice = scanner.nextInt();
					if (choice >= 1 && choice <= 3)
						validInput = true;
					else
						System.out.println("Invalid selection: Please enter either 1, 2 or 3.\n\n");
				} else {
					System.out.println("Invalid selection: Please enter a number.\n\n");
					scanner.nextLine();
				}
			} while (!validInput);
			scanner.nextLine();

			if (choice == 3) {
				exit = true;
				break;
			}

			switch (choice) {
			case 1:
				boolean fileExist = false;
				String filename = "";
				while (!fileExist) {
					System.out.print("Enter the file directory/name (or press Enter to go back): ");
					filename = scanner.nextLine().trim();
					if (filename.isEmpty()) {
						break;
					}
					File file = new File(filename);
					if (file.exists() && !file.isDirectory()) {
						fileExist = true;
					} else {
						System.out.println("Error: " + filename + " not found.\n\n");
					}
				}
				if (fileExist) {
					provider = new FileJobProvider(filename);
				}
				break;

			case 2:
				validInput = false;
				RandomJobProvider randProvider = null;

				do {
					System.out.print("\nEnter number of jobs to generate: ");
					if (scanner.hasNextInt()) {
						int numbersOfJobs = scanner.nextInt();
						scanner.nextLine();
						if (numbersOfJobs > 0) {
							randProvider = new RandomJobProvider(numbersOfJobs);
							validInput = true;
						} else
							System.out.println("Invalid selection: Please enter a number greater than 0.\n\n");
					} else {
						System.out.println("Invalid selection: Please enter a number.\n\n");
						scanner.nextLine();
					}
				} while (!validInput);

				validInput = false;
				do {
					System.out.print("\nEnter Minimum Deadline: ");
					if (scanner.hasNextInt()) {
						int minD = scanner.nextInt();
						scanner.nextLine();
						System.out.print("Enter Maximum Deadline: ");
						if (scanner.hasNextInt()) {
							int maxD = scanner.nextInt();
							validInput = randProvider.setDeadlineRange(minD, maxD);
							if (!validInput) {
								System.out.println(">> Error: Invalid range (Ensure Min >= 1, Min <= Max and Max <= " + JobProvider.MAX_DEADLINE + ").");
							}
						} else {
							System.out.println(">> Error: Please enter a valid number for Maximum.");
							scanner.nextLine();
						}
					} else {
						System.out.println(">> Error: Please enter a valid number for Minimum.");
						scanner.nextLine();
					}
				} while (!validInput);

				validInput = false;
				do {
					System.out.print("\nEnter Minimum Profit: ");
					if (scanner.hasNextDouble()) {
						double minP = scanner.nextDouble();
						scanner.nextLine();
						System.out.print("Enter Maximum Profit: ");
						if (scanner.hasNextDouble()) {
							double maxP = scanner.nextDouble();
							validInput = randProvider.setProfitRange(minP, maxP);
							if (!validInput) {
								System.out.println(">> Error: Invalid range (Ensure Min >= 0 and Min < Max).");
							}
						} else {
							System.out.println(">> Error: Please enter a valid number for Maximum.");
							scanner.nextLine();
						}
					} else {
						System.out.println(">> Error: Please enter a valid number for Minimum.");
						scanner.nextLine();
					}
				} while (!validInput);
				provider = randProvider;
				break;
			}

			if (provider != null) {
				List<Job> jobList = provider.getJobs();
				if (jobList == null || jobList.isEmpty()) {
					System.out.println("\nNo jobs were loaded. Please check your input source.");
				} else {
					boolean keepRunning = true;
					while (keepRunning) {
						JobSequenceAlgorithm algorithm = null;
						validInput = false;
						do {
							System.out.println("\n\n------------------------------------");
							System.out.println("Select an algorithm:");
							System.out.println("1. Greedy Profit-based");
							System.out.println("2. Branch and Bound");
							System.out.println("3. Dynamic Programming");
							System.out.println("4. Backtracking");
							System.out.println("5. Exit to Main menu to change Data");
							System.out.println("6. Exit program");
							System.out.print("\nEnter your selection (1 - 6):");

							if (scanner.hasNextInt()) {
								int selection = scanner.nextInt();
								scanner.nextLine();
								switch (selection) {

								case 1:
									algorithm = new GreedyAlgorithms();
									validInput = true;
									break;

								case 2:
									algorithm = new BranchAndBoundAlgorithm();
									validInput = true;
									break;

								case 3:
									algorithm = new DynamicProgrammingAlgorithm();
									validInput = true;
									break;

								case 4:
									algorithm = new BacktrackingAlgorithm();
									validInput = true;
									break;

								case 5:
									keepRunning = false;
									break;

								case 6:
									keepRunning = false;
									exit = true;
									break;

								default:
									System.out.println("Invalid selection!");
								}
							} else {
								System.out.println("Please enter a number!");
								scanner.nextLine();
							}
						} while (!validInput && keepRunning);

						if (algorithm != null) {
							// 1st requirement
							System.out.println("\nCurrent dataset");
							System.out.printf("%-10s %-15s %-10s%n", "Job ID", "Deadline", "Profit");
							for (Job job : jobList) {
								System.out.println(job.toString());
							}

							List<Job> selectedJobs = algorithm.solve(jobList);
							System.out.println("\nSelected algorithm:" + algorithm.getName());

							// 2nd requirement
							System.out.println("\nFinal selected job:");
							System.out.printf("%-6s %-10s %-15s %-10s%n", "Slot", "Job ID", "Deadline", "Profit");
							for (int i = 0; i < selectedJobs.size(); i++) {
								Job job = selectedJobs.get(i);
								System.out.printf("%-6d %s%n",(i + 1), job == null ? "(empty)" : job.toString());
							}

							// 3rd requirement
							Set<Job> selectedSet = new HashSet<>(selectedJobs);
							List<Job> unselectedJobs = new ArrayList<>();

							for (Job job : jobList) {
								if(!selectedSet.contains(job)) {
									unselectedJobs.add(job);
								}
							}
							System.out.println("\nFinal unselected job:");
							System.out.printf("%-6s %-10s %-15s %-10s%n", "No.", "Job ID", "Deadline", "Profit");
							for (int i = 0; i < unselectedJobs.size(); i++) {
								System.out.printf("%-6d %s%n", (i + 1), unselectedJobs.get(i).toString());
							}

							// 4th requirement
							double totalProfit = 0;
							for (Job job : selectedJobs) {
								if (job != null) {
									totalProfit += job.getProfit();
								}
							}
							System.out.printf("\nTotal profit: $%.2f", totalProfit);

						}
					}
				}
			}
		} while (!exit);
		System.out.println("\nExiting program.");
		scanner.close();
	}
}
