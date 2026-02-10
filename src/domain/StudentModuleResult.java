package domain;
import java.util.List;

public final class StudentModuleResult {
	public final Student student_data;
	public final CourseModule module;
	private final List<Double> scores; // Course Work Percentage
	
	public StudentModuleResult(
		Student student,
		CourseModule moduleAssigned,
		List<Double> scoreAchieved	
	) {
		// Validate that each assignment has a corresponding score
		if (scoreAchieved.size() != moduleAssigned.assignments()) {
			throw new IllegalArgumentException("The number of scores achieved does not match the number of assignments");
		}
		this.student_data = student;
		this.module = moduleAssigned;
		this.scores = List.copyOf(scoreAchieved);
	}
	
	// Calculate the student's final weighted score for the module
	public double finalScore() {
		double total = 0;
		// Iterate through all assignment scores
		for (int i = 0; i < scores.size(); i++) {
			total += scores.get(i) * module.importance().get(i) / 100; // example 40 * 30 / 100 // look at student_results and modules.csv
		}
		return total;
	}
	
	// Determines whether the student has passed the module.
	public boolean isPass() {
		return finalScore() >= module.passThreshold();
	}
	
	// Returns the letter grade for the student's final score.
	public String grade() {
		return module.gradeFor(finalScore()).getChar();
	}
}
