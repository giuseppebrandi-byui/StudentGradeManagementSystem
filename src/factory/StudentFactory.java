package factory;

import java.util.Arrays;
import java.util.List;
import domain.*;

public class StudentFactory {
	private StudentFactory() {
		
	}
	
	public static Student fromCSV(
		String csv
	) {
		var fileElements = csv.split(",");
		if (fileElements.length < 4) {
			throw new IllegalArgumentException("Invalid csv line!: " + csv);
		}
		// Save the student's name in a variable
		var studentName = fileElements[0];
		// Save the student's age
		var age = Integer.parseInt(fileElements[1]);
		// Save number of courses
		var numCourses = fileElements[2];
		// Save modules names
		// Create a list 
		List<String>moduleCourses = Arrays.stream(fileElements, 3, fileElements.length)
			.toList();
		if (moduleCourses.size() != Integer.parseInt(numCourses)) {
			throw new IllegalArgumentException("The number of modules does not correspond to the coursework list!");
		}
		return new Student(studentName, age, moduleCourses);
	}

}
