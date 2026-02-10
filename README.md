# Overview

{Important! Do not say in this section that this is college assignment. Talk about what you are trying to accomplish as a software engineer to further your learning.}
Learning new languages and technologies is the lifeblood of a successful software developer. To become more competitive in the job's market is important to master languages such as Java, C++, C#, Python and so on. Java is good starting point to learn object oriented programming.

{Provide a description of the software that you wrote to demonstrate the Java language.}
This a student grade management system designed to compute the final grade of a student given modules, weight for each course work, and the assignments' grades.
We will have ‘min’, ‘max’, and ‘gradeChar’ variables. In the save file Grade.java we will have setters and getters. For instance, the getChar() will get the letter of the grade while the getter matches() will return the value of type boolean that will check if the final score is between a min and max value. The function finalScore() will return the student final score which is calculated from each assignment. To do so, I will use a for loop which will iterate each value from a list called scoresAchieved. 

{Describe your purpose for writing this software.}
The purpose for writing this program is to become more familiar with the Java programming language. Java is one of the most popular programming languages. It is versatile, high-performance, and used for mobile, web, and backend applications. There are also core concepts in Java such as factories which are quite new to me. I also decided to use Java 25 to compare it to my previous experience with the language from previous courses taken with codecademy. 

{Provide a link to your YouTube demonstration. It should be a 4-5 minute demo of the software running and a walkthrough of the code. Focus should be on sharing what you learned about the language syntax.}

[Software Demo Video](https://youtu.be/tOw2M98zNl4)

# Development Environment

{Describe the tools that you used to develop the software}
To build this program, I have used Eclipse IDE which is considered the leading open platform for developers and Visual Studio Code.


{Describe the programming language that you used and any libraries.}
The program is built in Java 25. The most common libraries used are java.util, java.io, and java.nio. Additionally, I have used the package domain and package factory. To read and write from .csv files I used the file related libraries such as nio.file.Path and nio.Files. To store our data, I used a variety of types coming from java.util.Arrays, java.util.List, and java.util.Map. I have compartmentalized logic and data in different packages, data for input/output files, domain for classes that provides me with a source of truth showing the shape of the object.   

# Useful Websites

{Make a list of websites that you found helpful in this project}

- [Baeldung](https://www.baeldung.com/java-record-keyword)
- [The Server Side](https://www.theserverside.com/video/How-Java-17-records-work)
- [Udemy](https://www.udemy.com/course/mastering-java-basics/)
- [YouTube](https://www.youtube.com/watch?v=dvDcGeBG5FQ&t=121s)

# Future Work

{Make a list of things that you need to fix, improve, and add in the future.}

- Build a more appealing user interface. Java allows programmers to use graphic interfaces.
- Allow the administrator and general user to have different grade of accessibility. This can be achieved by implementing a database.
- Be able to produce different kind of reports. 