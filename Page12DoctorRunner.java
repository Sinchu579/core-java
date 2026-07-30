class Page12DoctorRunner{
	
	public static void main(String hospital[]){
		
		//page 12
		//doctor-1
		Doctor doctor1 = new Doctor();
		doctor1.doctorId = 130;
		doctor1.doctorName = "Anita Mathew";
		doctor1.designation = "Director";
		String doctor1Specializations[] = {" Internal Medicine", "General Physician"};
		doctor1.specializations = doctor1Specializations;
		doctor1.experience = "17 Years";
		doctor1.fees = 1500;
		
		System.out.println("Page-12 Doctors details are:\n");
		
		System.out.println("Doctor ID is " + doctor1.doctorId);
		System.out.println("Doctor name is " + doctor1.doctorName);
		System.out.println("Designation is " + doctor1.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor1.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor1.experience);
		System.out.println("Fees for treatment is " + doctor1.fees);
		
		//doctor-2
		Doctor doctor2 = new Doctor();
		doctor2.doctorId = 131;
		doctor2.doctorName = "Anjana Singh";
		doctor2.designation = "Director";
		String doctor2Specializations[] = {"Obstetrics and Gynaecology"};
		doctor2.specializations = doctor2Specializations;
		doctor2.experience = "23 Years";
		doctor2.fees = 1200;
		
		System.out.println("\nDoctor ID is " + doctor2.doctorId);
		System.out.println("Doctor name is " + doctor2.doctorName);
		System.out.println("Designation is " + doctor2.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor2.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor2.experience);
		System.out.println("Fees for treatment is " + doctor2.fees);
		
		//doctor-3
		Doctor doctor3 = new Doctor();
		doctor3.doctorId = 132;
		doctor3.doctorName = "Anuja Porwal";
		doctor3.designation = "Director";
		String doctor3Specializations[] = {"Nephrology "};
		doctor3.specializations = doctor3Specializations;
		doctor3.experience = "15 Years";
		doctor3.fees = 1400;
		
		System.out.println("\nDoctor ID is " + doctor3.doctorId);
		System.out.println("Doctor name is " + doctor3.doctorName);
		System.out.println("Designation is " + doctor3.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor3.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor3.experience);
		System.out.println("Fees for treatment is " + doctor3.fees);
		
		//doctor-4
		Doctor doctor4 = new Doctor();
		doctor4.doctorId = 133;
		doctor4.doctorName = "Anup Gulati";
		doctor4.designation = "Director";
		String doctor4Specializations[] = {"Urology"};
		doctor4.specializations = doctor4Specializations;
		doctor4.experience = "20 Years";
		doctor4.fees = 900;
		
		System.out.println("\nDoctor ID is " + doctor4.doctorId);
		System.out.println("Doctor name is " + doctor4.doctorName);
		System.out.println("Designation is " + doctor4.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor4.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor4.experience);
		System.out.println("Fees for treatment is " + doctor4.fees);
		
		//doctor-5
		Doctor doctor5 = new Doctor();
		doctor5.doctorId = 134;
		doctor5.doctorName = "Anupam Jindal";
		doctor5.designation = "Director";
		String doctor5Specializations[] = {"Neurosurgery"};
		doctor5.specializations = doctor5Specializations;
		doctor5.experience = "25 Years";
		doctor5.fees = 1050;
		
		System.out.println("\nDoctor ID is " + doctor5.doctorId);
		System.out.println("Doctor name is " + doctor5.doctorName);
		System.out.println("Designation is " + doctor5.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor5.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor5.experience);
		System.out.println("Fees for treatment is " + doctor5.fees);
		
		//doctor-6
		Doctor doctor6 = new Doctor();
		doctor6.doctorId = 135;
		doctor6.doctorName = "Aparna Jaswal";
		doctor6.designation = "Director";
		String doctor6Specializations[] = {"Cardiac Sciences", "Electrophysiology"};
		doctor6.specializations = doctor6Specializations;
		doctor6.experience = "19 Years";
		doctor6.fees = 2000;
		
		System.out.println("\nDoctor ID is " + doctor6.doctorId);
		System.out.println("Doctor name is " + doctor6.doctorName);
		System.out.println("Designation is " + doctor6.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor6.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor6.experience);
		System.out.println("Fees for treatment is " + doctor6.fees);
		
		//doctor-7
		Doctor doctor7 = new Doctor();
		doctor7.doctorId = 136;
		doctor7.doctorName = "Archit Pandit";
		doctor7.designation = "Director";
		String doctor7Specializations[] = {"Oncology", "Head and Neck Oncosurgery", "Surgical Oncology", "Gynaecologic Oncology", "Robotic Surgery"};
		doctor7.specializations = doctor7Specializations;
		doctor7.experience = "15 Years";
		doctor7.fees = 1500;
		
		System.out.println("\nDoctor ID is " + doctor7.doctorId);
		System.out.println("Doctor name is " + doctor7.doctorName);
		System.out.println("Designation is " + doctor7.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor7.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor7.experience);
		System.out.println("Fees for treatment is " + doctor7.fees);
		
		//doctor-8
		Doctor doctor8 = new Doctor();
		doctor8.doctorId = 137;
		doctor8.doctorName = "Arpana Jain";
		doctor8.designation = "Director";
		String doctor8Specializations[] = {"Obstetrics and Gynaecology"};
		doctor8.specializations = doctor8Specializations;
		doctor8.experience = "27 Years";
		doctor8.fees = 1500;
		
		System.out.println("\nDoctor ID is " + doctor8.doctorId);
		System.out.println("Doctor name is " + doctor8.doctorName);
		System.out.println("Designation is " + doctor8.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor8.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor8.experience);
		System.out.println("Fees for treatment is " + doctor8.fees);
		
		//doctor-9
		Doctor doctor9 = new Doctor();
		doctor9.doctorId = 138;
		doctor9.doctorName = "Arun Kumar";
		doctor9.designation = "Director MICU";
		String doctor9Specializations[] = {"Support Specialties", "Intensive Care and Critical Care", "Cardiac Sciences", "Interventional Cardiology"};
		doctor9.specializations = doctor9Specializations;
		doctor9.experience = "20 Years";
		doctor9.fees = 1050;
		
		System.out.println("\nDoctor ID is " + doctor9.doctorId);
		System.out.println("Doctor name is " + doctor9.doctorName);
		System.out.println("Designation is " + doctor9.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor9.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor9.experience);
		System.out.println("Fees for treatment is " + doctor9.fees);
		
		//doctor-10
		Doctor doctor10 = new Doctor();
		doctor10.doctorId = 139;
		doctor10.doctorName = "Arupratan Dutta";
		doctor10.designation = "Director";
		String doctor10Specializations[] = {"Nephrology"};
		doctor10.specializations = doctor10Specializations;
		doctor10.experience = "35 Years";
		doctor10.fees = 2000;
		
		System.out.println("\nDoctor ID is " + doctor10.doctorId);
		System.out.println("Doctor name is " + doctor10.doctorName);
		System.out.println("Designation is " + doctor10.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor10.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor10.experience);
		System.out.println("Fees for treatment is " + doctor10.fees);
		
		//doctor-11
		Doctor doctor11 = new Doctor();
		doctor11.doctorId = 140;
		doctor11.doctorName = "Arvind Goyal";
		doctor11.designation = "Director";
		String doctor11Specializations[] = {"Urology"};
		doctor11.specializations = doctor11Specializations;
		doctor11.experience = "33 Years";
		doctor11.fees = 2000;
		
		System.out.println("\nDoctor ID is " + doctor11.doctorId);
		System.out.println("Doctor name is " + doctor11.doctorName);
		System.out.println("Designation is " + doctor11.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor11.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor11.experience);
		System.out.println("Fees for treatment is " + doctor11.fees);
		
		//doctor-12
		Doctor doctor12 = new Doctor();
		doctor12.doctorId = 141;
		doctor12.doctorName = "Arun Kumar Chopra";
		doctor12.designation = "Director";
		String doctor12Specializations[] = {"Cardiac Sciences", "Interventional Cardiology"};
		doctor12.specializations = doctor12Specializations;
		doctor12.experience = "22 Years";
		doctor12.fees = 1000;
		
		System.out.println("\nDoctor ID is " + doctor12.doctorId);
		System.out.println("Doctor name is " + doctor12.doctorName);
		System.out.println("Designation is " + doctor12.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor12.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor12.experience);
		System.out.println("Fees for treatment is " + doctor12.fees);
	}
}