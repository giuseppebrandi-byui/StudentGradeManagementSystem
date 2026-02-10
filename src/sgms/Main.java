package sgms;
import factory.*;
import java.util.List;
import java.util.stream.Collectors;
import java.nio.file.*;
import domain.*;
import java.util.Map;
import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;  // Import the IOException class
import java.time.LocalDate; // import the LocalDate class

public class Main {

	public static void main(String[] args) throws Exception {
		Path resultPath = Path.of("data", "student_results.csv");
		Path studentPath = Path.of("data", "students.csv");
		Path coursePath = Path.of("data", "modules.csv");
		
		List<domain.Student> students = StudentCVSReader.read(studentPath);
		List<CourseModule> modulesSystem = CourseModuleCSVReader.read(coursePath);
		
		Map<String, domain.Student> studentByName = students.stream()
			.collect(Collectors.toMap(domain.Student::name, s -> s));
		Map<String, CourseModule> courseByCode = modulesSystem.stream()
			.collect(Collectors.toMap(CourseModule::code, c -> c));
		List<StudentModuleResult> couseResults = StudentModuleResultCSVReader
			.read(resultPath, studentByName, courseByCode);
		
		try {
			  LocalDate currentDate = LocalDate.now(); // Create a date object
			  File report = new File("data", "report_"
		    		  .concat(currentDate.toString())
		    		  .concat(".txt"));
		      PrintWriter myWriter = new PrintWriter(report);
		      	myWriter.println("STUDENT OUTCOME");
				couseResults.forEach(z -> myWriter.printf(
						"%s (%s) | Score Achieved: %.2f | Grade: %s | %s %n", z.student_data.name(), z.module.code(), z.finalScore(), 
						z.grade(), z.isPass()?"The student has passed this academic term!":"The student has not achieved the minimum requirements!"
					));
		      myWriter.close();  // must close manually
		      
		      System.out.println();
				System.out.println("COURSE ASSIGNMENTS");
				modulesSystem.forEach(m -> System.out.printf(
					"%s (%s) => %d assignments %s %n", m.name(), m.code(), m.assignments(), m.importance()
				));
				
				System.out.println();
				System.out.println("COURSE ENROLLMENT");
				students.forEach(m -> System.out.printf(
					"%s (%d) => enrolledModules %s %n", m.name(), m.age(), m.moduleCodes()
				));
				
				System.out.println();
				System.out.println("STUDENT OUTCOME");
				couseResults.forEach(z -> System.out.printf(
					"%s (%s) | Score Achieved: %.2f | Grade: %s | %s %n", z.student_data.name(), z.module.code(), z.finalScore(), 
					z.grade(), z.isPass()?"The student has passed this academic term!":"The student has not achieved the minimum requirements!"
				));
		      
		    } catch (IOException e) {
		      System.out.println("An error occurred.");
		      e.printStackTrace();
		    }
		
	}

}
