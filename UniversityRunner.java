class UniversityRunner{
	
	public static void main(String study[]){
		String college = "RVCE";
		String[] clgName = University.getCoursesByCollegeName(college);
		
		System.out.println("List of courses in " + college + " college are");
		for(String courses : clgName){
			System.out.println(courses);
		}
		
		String college1 = "BIET";
		String[] clgName1 = University.getCoursesByCollegeName(college1);
		
		System.out.println("\nList of courses in " + college1 + " college are");
		for(String courses : clgName1){
			System.out.println(courses);
		}
	}
}