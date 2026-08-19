class TeamRunner{
	
	public static void main(String meet[]){
		
		Teams team = new Teams();
		
		Calendar calendar = new Calendar();
		
		team.calendar = calendar;
		
		Meeting meeting = new Meeting();
		meeting.meetingTitle = "Basics of Java";
		meeting.date = "19-08-2026";
		meeting.startTime = "2:00pm";
		meeting.endTime = "3:00pm";
		meeting.duration = "1hr";
		meeting.isAllDay = false;
		
		calendar.meeting = meeting;
		
		Inventee inventee = new Inventee();
		inventee.name = "Sinchana";
		inventee.email = "sinchusinchu0917@gmail.com";
		inventee.phoneNumber = 8792539952L;
		inventee.location = "Vijayanagar, Bangalore";
		
		meeting.inventee = inventee;
		
		team.printTeamDetails();
	}
}