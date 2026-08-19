class Meeting{
	
	String meetingTitle;
	
	Inventee inventee;
	
	String date;
	String startTime;
	String endTime;
	String duration;
	boolean isAllDay;
	
	public void printMeetingDetails(){
		System.out.println("\nfetching meeting details");
		System.out.println("Title of the meeting: " + meetingTitle);
		System.out.println("Date of the meeting: " + date);
		System.out.println("Start time of the meeting: " + startTime);
		System.out.println("End time of the meeting: " + endTime);
		System.out.println("Duration of the meeting: " + duration);
		System.out.println("Meeting is there everyday: " + isAllDay);
		
		inventee.printInventeeDetails();
	}
}