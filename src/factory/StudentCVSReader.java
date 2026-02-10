package factory;
import java.util.List;
import domain.*;
import java.io.IOException;
import java.nio.file.*;


public class StudentCVSReader {
	private StudentCVSReader() {
		
	}
	public static List<Student> read(Path csvPath) throws IOException {
		try (var lines = Files.lines(csvPath)) {
			return lines.filter(line -> !line.isBlank())
					.map(StudentFactory::fromCSV)
					.toList();
		}
	}
}
