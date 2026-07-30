class Page1DoctorRunner{
	
	public static void main(String hospital[]){
		
		//page 1
		//doctor-1
		Doctor doctor1 = new Doctor();
		doctor1.doctorId = 1;
		doctor1.doctorName = "Anoop Misra";
		doctor1.designation = "Executive Chairman Fortis C Doc";
		String doctor1Specializations[] = {"Diabetology", "Endocrinology"};
		doctor1.specializations = doctor1Specializations;
		doctor1.experience = "40 Years";
		doctor1.fees = 2800;
		
		System.out.println("Page-1 Doctors details are:\n");
		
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
		doctor2.doctorId = 2;
		doctor2.doctorName = "Amit Javed";
		doctor2.designation = "Principal Director";
		String doctor2Specializations[] = {"General Surgery", "Bariatric Surgery", "Robotic Surgery", "General Surgery", "General and Minimal Access Surgery", "General and Laparoscopic Surgery"};
		doctor2.specializations = doctor2Specializations;
		doctor2.experience = "25 Years";
		doctor2.fees = 1500;
		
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
		doctor3.doctorId = 3;
		doctor3.doctorName = "Manjinder Sandhu";
		doctor3.designation = "Principal Director Cardiology";
		String doctor3Specializations[] = {"Cardiac Sciences", "Interventional Cardiology"};
		doctor3.specializations = doctor3Specializations;
		doctor3.experience = "35 Years";
		doctor3.fees = 2000;
		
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
		doctor4.doctorId = 4;
		doctor4.doctorName = "Ajay Agarwal";
		doctor4.designation = "Chairman - Internal Medicine";
		String doctor4Specializations[] = {"Support Specialties", "General Physician", "Internal Medicine"};
		doctor4.specializations = doctor4Specializations;
		doctor4.experience = "25 Years";
		doctor4.fees = 1400;
		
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
		doctor5.doctorId = 5;
		doctor5.doctorName = "Ajay Kaul";
		doctor5.designation = "Chairman Cardiac Science";
		String doctor5Specializations[] = {"Cardiac Sciences", "Vascular Surgery", "Heart Transplant", "Adult and Paediatric Cardiothoracic and Vascular Surgery(CTVS)"};
		doctor5.specializations = doctor5Specializations;
		doctor5.experience = "38 Years";
		doctor5.fees = 1600;
		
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
		doctor6.doctorId = 6;
		doctor6.doctorName = "Ajay Kumar Kriplani";
		doctor6.designation = "Principal Director";
		String doctor6Specializations[] = {"General Surgery", "General and Minimal Access Surgery", "General and Laparoscopic Surgery", "Gastroenterology and Hepatobiliary Sciences", "Metabolic & Bariatric Surgery", "GI, Minimal Access and Bariatric Surgery", "Robotic Surgery"};
		doctor6.specializations = doctor6Specializations;
		doctor6.experience = "40 Years";
		doctor6.fees = 1500;
		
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
		doctor7.doctorId = 7;
		doctor7.doctorName = "Ajit Singh Narula";
		doctor7.designation = "Principal Director Nephrology";
		String doctor7Specializations[] = {"Organ Transplant", "Kidney Transplant", "Nephrology"};
		doctor7.specializations = doctor7Specializations;
		doctor7.experience = "40 Years";
		doctor7.fees = 2000;
		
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
		doctor8.doctorId = 8;
		doctor8.doctorName = "Amite Pankaj Aggarwal";
		doctor8.designation = "Principal Director & HOD - Orthopaedics";
		String doctor8Specializations[] = {"Orthopaedics", "Orthopaedics and Joint Replacement", "Sports Medicine", "Robotic and Computer navigated Joint reconstruction"};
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
		doctor9.doctorId = 9;
		doctor9.doctorName = "Anil Mandhani";
		doctor9.designation = "Chairman-Urology";
		String doctor9Specializations[] = {"Urology", "Uro-Oncology", "Robotic Surgery", "Organ Transplant", "Kidney Transplant"};
		doctor9.specializations = doctor9Specializations;
		doctor9.experience = "35 Years";
		doctor9.fees = 2000;
		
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
		doctor10.doctorId = 10;
		doctor10.doctorName = "Anil Saxena";
		doctor10.designation = "Chairman Cardiology";
		String doctor10Specializations[] = {"Cardiac Sciences", "Electrophysiology"};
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
		doctor11.doctorId = 11;
		doctor11.doctorName = "Anita Saxena";
		doctor11.designation = "Executive Director Paediatric Cardiology";
		String doctor11Specializations[] = {"Paediatrics", "Paediatric Cardiac Sciences"};
		doctor11.specializations = doctor11Specializations;
		doctor11.experience = "40 Years";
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
		doctor12.doctorId = 12;
		doctor12.doctorName = "Ankur BAHL";
		doctor12.designation = "Principal Director Medical Oncology";
		String doctor12Specializations[] = {"Oncology", "Medical Oncology"};
		doctor12.specializations = doctor12Specializations;
		doctor12.experience = "20 Years";
		doctor12.fees = 1800;
		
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