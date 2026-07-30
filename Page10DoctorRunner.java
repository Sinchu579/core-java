class Page10DoctorRunner{
	
	public static void main(String hospital[]){
		
		//page 10
		//doctor-1
		Doctor doctor1 = new Doctor();
		doctor1.doctorId = 106;
		doctor1.doctorName = "Umesh Deshmukh";
		doctor1.designation = "Senior Director";
		String doctor1Specializations[] = {"Support Specialties", "Anaesthesia"};
		doctor1.specializations = doctor1Specializations;
		doctor1.experience = "20 Years";
		doctor1.fees = 1200;
		
		System.out.println("Page-10 Doctors details are:\n");
		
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
		doctor2.doctorId = 107;
		doctor2.doctorName = "Vikas Maurya";
		doctor2.designation = "Senior Director ";
		String doctor2Specializations[] = {"Pulmonology", "Sleep Medicine", "Pulmonology and Critical care", "Interventional Pulmonology"};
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
		doctor3.doctorId = 108;
		doctor3.doctorName = "Vikram Sharma";
		doctor3.designation = "Senior Director";
		String doctor3Specializations[] = {"Urology", "Uro-Oncology"};
		doctor3.specializations = doctor3Specializations;
		doctor3.experience = "39 Years";
		doctor3.fees = 3000;
		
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
		doctor4.doctorId = 109;
		doctor4.doctorName = "Vimal Grover";
		doctor4.designation = "Senior Director";
		String doctor4Specializations[] = {"Obstetrics and Gynaecology"};
		doctor4.specializations = doctor4Specializations;
		doctor4.experience = "45 Years";
		doctor4.fees = 2000;
		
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
		doctor5.doctorId = 110;
		doctor5.doctorName = "Vinay Samuel Gaikwad";
		doctor5.designation = "Senior Director";
		String doctor5Specializations[] = {"Oncology", "Surgical Oncology", "GI Oncology", "Robotic Surgery"};
		doctor5.specializations = doctor5Specializations;
		doctor5.experience = "24 Years";
		doctor5.fees = 1500;
		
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
		doctor6.doctorId = 111;
		doctor6.doctorName = "Vinayak Agrawal";
		doctor6.designation = "Senior Director";
		String doctor6Specializations[] = {"Cardiac Sciences", "Non-Invasive Cardiology"};
		doctor6.specializations = doctor6Specializations;
		doctor6.experience = "24 Years";
		doctor6.fees = 1800;
		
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
		doctor7.doctorId = 112;
		doctor7.doctorName = "Vineeta Goel";
		doctor7.designation = "Senior Director";
		String doctor7Specializations[] = {"Oncology", "Radiation Oncology"};
		doctor7.specializations = doctor7Specializations;
		doctor7.experience = "20 Years";
		doctor7.fees = 1200;
		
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
		doctor8.doctorId = 113;
		doctor8.doctorName = "Vineeta Taneja";
		doctor8.designation = "Senior Director";
		String doctor8Specializations[] = {"Internal Medicine", "Geriatric Medicine", "General Physician"};
		doctor8.specializations = doctor8Specializations;
		doctor8.experience = "25 Years";
		doctor8.fees = 1400;
		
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
		doctor9.doctorId = 114;
		doctor9.doctorName = "Vivek Jain";
		doctor9.designation = "Senior Director";
		String doctor9Specializations[] = {"Paediatrics"};
		doctor9.specializations = doctor9Specializations;
		doctor9.experience = "18 Years";
		doctor9.fees = 1500;
		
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
		doctor10.doctorId = 115;
		doctor10.doctorName = "Viney Jetley";
		doctor10.designation = "Director Cardiology";
		String doctor10Specializations[] = {"Cardiac Sciences", "Interventional Cardiology"};
		doctor10.specializations = doctor10Specializations;
		doctor10.experience = "28 Years";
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
		doctor11.doctorId = 116;
		doctor11.doctorName = "A.S. Bawa";
		doctor11.designation = "Director Urology";
		String doctor11Specializations[] = {"Urology", "Uro-Oncology", "Paediatric Urology"};
		doctor11.specializations = doctor11Specializations;
		doctor11.experience = "32 Years";
		doctor11.fees = 1400;
		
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
		doctor12.doctorId = 117;
		doctor12.doctorName = "Abhay Inderjit Ahluwalia";
		doctor12.designation = "Director Endocrinology";
		String doctor12Specializations[] = {"Diabetology/Endocrinology", " Metabolic Surgery"};
		doctor12.specializations = doctor12Specializations;
		doctor12.experience = "34 Years";
		doctor12.fees = 2000;
		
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