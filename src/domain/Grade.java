package domain;

public enum Grade {
	// Enumerate constants with their score ranges and letter grades
	A(93,100,"A"),
	A_MINUS(90,92,"A-"),
	B_PLUS(87,89,"B+"),
	B(83,86,"B"),
	B_MINUS(80,82,"B-"),
	C_PLUS(77,79,"C+"),
	C(73,76,"C"),
	C_MINUS(70,72,"C-"),
	D_PLUS(67,69,"D+"),
	D(63,66,"D"),
	D_MINUS(60,62,"D-"),
	F(0, 59,"F");
	
	private final double min;
	private final double max;
	private final String gradeChar;
	
	Grade(double minGrade, double maxGrade, String gradeChar) {
		this.min = minGrade;
		this.max = maxGrade;
		this.gradeChar = gradeChar;
	}
	
	// Checks whether a given numeric score falls within this grade's range.
	boolean matches(double score) {
		return score >= min && score <= max; 
	}
	
	// Returns the letter representation of the grade.
	public String getChar() {
		return gradeChar;
	}
	
}
