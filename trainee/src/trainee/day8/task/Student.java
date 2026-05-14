package trainee.day8.task;

import java.util.ArrayList;
import java.util.List;

public class Student {
	
	private String studentName;
	private List<Course> listCourse;
	
	public Student(String name) {
		studentName=name;
	}

	
	public void enrollCourse(Course c) {
		if(listCourse == null) {
			listCourse=new ArrayList<Course>();
		}
		listCourse.add(c);
	}
	
	
	public void ShowCourse() {
		int i=1;
		System.out.println("Student name: "+studentName);
		System.out.println("Student Enrolled courses are:");
		if(listCourse!=null) {
		for(Course course:listCourse) 
			System.out.println((i++)+"."+course.getCourseName());
		}else {
			System.out.println("No courses are enrolled");
		}
	}
}
