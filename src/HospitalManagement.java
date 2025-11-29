import java.util.*;

class doctor
{
    String d_id, d_name, d_specialist, d_appoint, d_qual, d_contact;
    int d_room;
	
    boolean isDoctorIdExists(String newId, int count1, doctor[] d) {
        for (int i = 0; i < count1; i++) {
            if (d[i].d_id.equals(newId)) {
                return true; // ID already exists
            }
        }
        return false; // ID does not exist
    }
	
    void new_doctor(doctor[] d, int count1)
    {
        Scanner input = new Scanner(System.in);
		System.out.println("Enter the following details of doctors: ");
		System.out.println();
        System.out.print("Id:- ");
        d_id = input.nextLine();
        input.close();
		
        while (isDoctorIdExists(d_id, count1, d)) {
            System.out.println("Doctor with ID " + d_id + " already exists. Please enter a different ID.");
            System.out.print("Id:- ");
            d_id = input.nextLine();
        }
		
        System.out.print("Name:- ");
        d_name = input.nextLine();
        System.out.print("Specilization:- ");
        d_specialist = input.nextLine();
        System.out.print("Work time:- ");
        d_appoint = input.nextLine();
        System.out.print("Qualification:- ");
        d_qual = input.nextLine();
        System.out.print("Room No:- ");
        d_room = input.nextInt();
		input.nextLine();
		System.out.print("Contact no.:-");
        d_contact = input.nextLine();
    }
    void doctor_info()
    {
		System.out.printf("%-6s %-20s %-20s %-20s %-20s %-15s %-20s\n", d_id, d_name, d_specialist, d_appoint, d_qual, d_room, d_contact);
    }
}

class patient
{
    String p_id, p_name, p_disease, p_sex, admit_status;
    int p_age;
	
	// Helper method to check if a patient with the given ID already exists
    boolean isPatientIdExists(String newId, int count2, patient[] p) {
        for (int i = 0; i < count2; i++) {
            if (p[i].p_id.equals(newId)) {
                return true; // ID already exists
            }
        }
        return false; // ID does not exist
    }
	
    void new_patient(patient[] p, int count2)
    {
        Scanner input = new Scanner(System.in);
		System.out.println("Enter the following details of patient:");
		System.out.println();
        System.out.print("Id:- ");
        p_id = input.nextLine();
        input.close();
		
		// Check if the new ID already exists
        while (isPatientIdExists(p_id, count2, p)) {
            System.out.println("Patient with ID " + p_id + " already exists. Please enter a different ID.");
			System.out.println();
            System.out.print("Id:- ");
            p_id = input.nextLine();
        }
		
        System.out.print("Name:- ");
        p_name = input.nextLine();
        System.out.print("Disease:- ");
        p_disease = input.nextLine();
        System.out.print("Sex:- ");
        p_sex = input.nextLine();
        System.out.print("Admit_status(y or n):- ");
        admit_status = input.nextLine();
        System.out.print("Age:- ");
        p_age = input.nextInt();
    }
    void patient_info()
    {
        System.out.printf("%-10s %-18s %-22s %-22s %-20s %-20s\n", p_id, p_name, p_disease, p_sex, admit_status, p_age);
    }
}

class medicine
{
    String med_name, med_comp, exp_date;
    int med_cost, count;
    void new_medi()
    {
        Scanner input = new Scanner(System.in);
		System.out.println("Enter the following deatils of medicine:");
		System.out.println();
        System.out.print("Name:- ");
        med_name = input.nextLine();
        System.out.print("Company:- ");
        med_comp = input.nextLine();
        System.out.print("Expiry date:- ");
        exp_date = input.nextLine();
        System.out.print("Cost per tablet:- ");
        med_cost = input.nextInt();
        input.close();
    }
    void find_medi()
    {
        System.out.printf("%-20s %-25s %-25s %-25s\n", med_name, med_comp, exp_date, med_cost);
    }
}

class lab
{
    String lab_facility;
    int lab_cost;
    void new_feci()
    {
        Scanner input = new Scanner(System.in);
		System.out.println("Enter the following deatils of Laboratories:");
		System.out.println();
        System.out.print("Facility:- ");
        lab_facility = input.nextLine();
        System.out.print("Cost of Facility:- ");
        lab_cost = input.nextInt();
        input.close();
    }
    void faci_list()
    {
        System.out.printf("  %-40s %-25s\n", lab_facility, lab_cost);
    }
}

class facility 
{
    String fac_name;
	int fac_No;
	
    void add_faci()
    {
        Scanner input = new Scanner(System.in);
		System.out.println("Enter the following deatils of facility:");
		System.out.println();
        System.out.print("Facility:- ");
        fac_name = input.nextLine();
		System.out.print("Helpline No:- ");
        fac_No = input.nextInt();
        input.close();
    }
    void show_faci()
    {
        System.out.printf("  %-50s %-25s\n", fac_name, fac_No);
    }
}

class staff
{
    String s_id, s_name, s_desg, s_sex;
    int salary;
	
	// Helper method to check if a staff with the given ID already exists
    boolean isStaffIdExists(String newId, int count6, staff[] s) {
        for (int i = 0; i < count6; i++) {
            if (s[i].s_id.equals(newId)) {
                return true; // ID already exists
            }
        }
        return false; // ID does not exist
    }
	
    void new_staff(staff[] s, int count6)
    {
        Scanner input = new Scanner(System.in);
		System.out.println("Enter the following details of staff: ");
		System.out.println();
        System.out.print("Id:- ");
        s_id = input.nextLine();
		
		// Check if the new ID already exists
        while (isStaffIdExists(s_id, count6, s)) {
            System.out.println("Staff with ID " + s_id + " already exists. Please enter a different ID.");
            System.out.print("Id:-");
            s_id = input.nextLine();
        }
		
        System.out.print("Name:-");
        s_name = input.nextLine();
        System.out.print("Desigination:-");
        s_desg = input.nextLine();
        System.out.print("Sex:-");
        s_sex = input.nextLine();
        System.out.print("Salary:-");
        salary = input.nextInt();

        input.close();
    }
    void staff_info()
    {
        System.out.printf("%-10s %-18s %-20s %-17s %-20s\n", s_id, s_name, s_desg, s_sex, salary);
    }
}

class HospitalManagement
{
    public static void main(String args[])
    {
        int count1 = 4, count2 = 4, count3 = 4, count4 = 4, count5 = 4, count6 = 6;

        System.out.println("\n----------------------------------------------------------------------------------------");
        System.out.println("                     *** Welcome to Hospital Management System ***");
        System.out.println("----------------------------------------------------------------------------------------");
        doctor[] d = new doctor[25];
        patient[] p = new patient[100];
        lab[] l = new lab[20];
        facility[] f = new facility[20];
        medicine[] m = new medicine[100];
        staff[] s = new staff[100];

        int i;
        for (i = 0; i < 25; i++)
            d[i] = new doctor();
        for (i = 0; i < 100; i++)
            p[i] = new patient();
        for (i = 0; i < 20; i++)
            l[i] = new lab();
        for (i = 0; i < 20; i++)
            f[i] = new facility();
        for (i = 0; i < 100; i++)
            m[i] = new medicine();
        for (i = 0; i < 100; i++)
            s[i] = new staff();

        d[0].d_id = "21";
        d[0].d_name = "Dr.Ghanendra";
        d[0].d_specialist = "ENT";
        d[0].d_appoint = "5-11AM";
        d[0].d_qual = "MBBS";
        d[0].d_room = 17;
		d[0].d_contact = "210-845714977";
        d[1].d_id = "32";
        d[1].d_name = "Dr.Vikram";
        d[1].d_specialist = "Physician";
        d[1].d_appoint = "10-3AM";
        d[1].d_qual = "MD";
        d[1].d_room = 45;
		d[1].d_contact = "210-845498977";
        d[2].d_id = "17";
        d[2].d_name = "Dr.Rekha";
        d[2].d_specialist = "Surgeon";
        d[2].d_appoint = "8-2AM";
        d[2].d_qual = "BDM";
        d[2].d_room = 8;
		d[2].d_contact = "210-845717487";
        d[3].d_id = "33";
        d[3].d_name = "Dr.Pramod";
        d[3].d_specialist = "Artho";
        d[3].d_appoint = "10-4PM";
        d[3].d_qual = "MS";
        d[3].d_room = 40;
		d[3].d_contact = "210-479714977";

        p[0].p_id = "12";
        p[0].p_name = "Pankaj";
        p[0].p_disease = "Cancer";
        p[0].p_sex = "Male";
        p[0].admit_status = "y";
        p[0].p_age = 30;
        p[1].p_id = "13";
        p[1].p_name = "Sumit";
        p[1].p_disease = "Cold";
        p[1].p_sex = "Male";
        p[1].admit_status = "y";
        p[1].p_age = 23;
        p[2].p_id = "14";
        p[2].p_name = "Alok";
        p[2].p_disease = "Maleriya";
        p[2].p_sex = "Male";
        p[2].admit_status = "y";
        p[2].p_age = 45;
        p[3].p_id = "15";
        p[3].p_name = "Ravi";
        p[3].p_disease = "Diabetes";
        p[3].p_sex = "Male";
        p[3].admit_status = "y";
        p[3].p_age = 25;

        m[0].med_name = "Corex";
        m[0].med_comp = "Cino pvt";
        m[0].exp_date = "9-5-16";
        m[0].med_cost = 55;
        m[1].med_name = "Nytra";
        m[1].med_comp = "Ace pvt";
        m[1].exp_date = "4-4-15";
        m[1].med_cost = 500;
        m[2].med_name = "Brufa";
        m[2].med_comp = "Reckitt";
        m[2].exp_date = "12-7-17";
        m[2].med_cost = 50;
        m[3].med_name = "Pride";
        m[3].med_comp = "DDF pvt";
        m[3].exp_date = "12-4-12";
        m[3].med_cost = 1100;

        l[0].lab_facility = "X-ray";
        l[0].lab_cost = 800;
        l[1].lab_facility = "CT Scan";
        l[1].lab_cost = 1200;
        l[2].lab_facility = "OR Scan";
        l[2].lab_cost = 500;
        l[3].lab_facility = "Blood Bank";
        l[3].lab_cost = 50;

        f[0].fac_name = "Ambulance";
		f[0].fac_No = 108;
        f[1].fac_name = "Admit Facility";
		f[1].fac_No = 1599;
        f[2].fac_name = "Canteen";
		f[2].fac_No = 1022;
        f[3].fac_name = "Emergency";
		f[3].fac_No = 110;

        s[0].s_id = "22";
        s[0].s_name = "Prakash";
        s[0].s_desg = "Worker";
        s[0].s_sex = "Male";
        s[0].salary = 5000;
        s[1].s_id = "23";
        s[1].s_name = "Komal";
        s[1].s_desg = "Nurse";
        s[1].s_sex = "Female";
        s[1].salary = 2000;
        s[2].s_id = "24";
        s[2].s_name = "Raju";
        s[2].s_desg = "Worker";
        s[2].s_sex = "Male";
        s[2].salary = 5000;
        s[3].s_id = "25";
        s[3].s_name = "Rani";
        s[3].s_desg = "Nurse";
        s[3].s_sex = "Female";
        s[3].salary = 20000;
		s[4].s_id = "26";
        s[4].s_name = "Ram";
        s[4].s_desg = "Security";
        s[4].s_sex = "male";
        s[4].salary = 15000;
		s[5].s_id = "27";
        s[5].s_name = "Syam";
        s[5].s_desg = "Security";
        s[5].s_sex = "male";
        s[5].salary = 14000;
		
        Scanner input = new Scanner(System.in);
		
        int choice, j, c1, status = 0, s1 , s2 , s3 , s4 , s5 , s6;
        while (status == 0)
        {
            System.out.println("\n                                    MAIN MENU");
            System.out.println("----------------------------------------------------------------------------------------");
            System.out.println("1.Doctos   2.Patients   3.Medicines   4.Laboratories   5.Facilities   6.Staff   7.Exit ");
            System.out.println("----------------------------------------------------------------------------------------");
			System.out.println();
			System.out.print("Which section would you like to explore? (Enter the corresponding number): ");
            choice = input.nextInt();
            switch (choice)
            {
                case 1:
                    {
						System.out.println();
                        System.out.println("----------------------------------------------------------------------------------------");
                        System.out.println("                                 ** DOCTOR SECTION **");
                        System.out.println("----------------------------------------------------------------------------------------");
                        s1 = 1;
						boolean b = true;
                        while (s1 == 1)
                        {
                            System.out.println("1.Add New Entry\n2.Existing Doctors List");
                            System.out.println();
                            System.out.print("Enter your choice: ");
                            c1 = input.nextInt();
							System.out.println();
                            switch (c1)
                            {
                                case 1:
                                    {
                                        d[count1].new_doctor(d, count1);
                                        count1++;
                                        break;
                                    }
                                case 2:
                                    {
                                        System.out.println("--------------------------------------------------------------------------------------------------------------------------");
                                        System.out.println("id \tName \t\t   Specilist \t\t Timing \t   Qualification \t Room No. \t   Contact No.");
                                        System.out.println("--------------------------------------------------------------------------------------------------------------------------");
                                        for (j = 0; j < count1; j++)
                                        {
                                            d[j].doctor_info();
                                        }
                                        break;
                                    }
								default:
									{
										System.out.println("You entered a Invalid choice!");
									}
                            }
							do 
							{
								System.out.print("\nPress 1 to return to the previous menu or 0 for the main menu: ");
								s1 = input.nextInt();
								System.out.println();
								if(s1 == 1 || s1 == 0) {
									break;
								}
								else {
									System.out.println();
									System.out.println("Please enter a valid choice");
								}
							}while(b);
                        }
                        break;
                    }
                case 2:
                    {
						System.out.println();
                        System.out.println("----------------------------------------------------------------------------------------");
                        System.out.println("                               ** PATIENT SECTION **");
                        System.out.println("----------------------------------------------------------------------------------------");
                        s2 = 1;
                        while (s2 == 1)
                        {
                            System.out.println("1.Add New Entry\n2.Existing Patients List");
							System.out.println();
							System.out.print("Enter your choice: ");
                            c1 = input.nextInt();
							System.out.println();
                            switch (c1)
                            {
                                case 1:
                                    {
                                        p[count2].new_patient(p, count2);
                                        count2++;
                                        break;
                                    }
                                case 2:
                                    {
                                        System.out.println("----------------------------------------------------------------------------------------------------");
										System.out.println("id  \t   Name \t      Disease \t\t    Gender \t\tAdmit Status \t\tAge");
                                        System.out.println("----------------------------------------------------------------------------------------------------");
                                        for (j = 0; j < count2; j++) {
                                            p[j].patient_info();
                                        }
                                        break;
                                    }
								default:
								{
									System.out.println("You entered a Invalid choice!");
								}
                            }
                            do 
							{
								System.out.print("\nPress 1 to return to the previous menu or 0 for the main menu: ");
								s2 = input.nextInt();
								if(s2 == 1 || s2 == 0) {
									break;
								}
								else {
									System.out.println();
									System.out.println("Please enter a valid choice");
								}
							}while(s2 != 0);
                        }
                        break;
                    }
                case 3:
                    {
                        s3 = 1;
						System.out.println();
                        System.out.println("----------------------------------------------------------------------------------------");
                        System.out.println("                               ** MEDICINE SECTION **");
                        System.out.println("----------------------------------------------------------------------------------------");
                        while (s3 == 1)
                        {
                            System.out.println("1.Add New Entry\n2.Existing Medicines List");
                            System.out.println();
                            System.out.print("Enter your choice: ");
                            c1 = input.nextInt();
							System.out.println();
                            switch (c1)
                            {
                                case 1:
                                    {
                                        m[count3].new_medi();
                                        count3++;
                                        break;
                                    }
                                case 2:
                                    {
                                        System.out.println("-----------------------------------------------------------------------------------");
                                        System.out.println("Name  \t\t     Company \t\t     Expiry Date \t      Cost/tablet");
                                        System.out.println("-----------------------------------------------------------------------------------");
                                        for (j = 0; j < count3; j++) {
                                            m[j].find_medi();
                                        }
                                        break;
                                    }
								default:
								{
									System.out.println("You entered a Invalid choice!");
								}
                            }
                            do 
							{
								System.out.print("\nPress 1 to return to the previous menu or 0 for the main menu: ");
								s3 = input.nextInt();
								System.out.println();
								if(s3 == 1 || s3 == 0) {
									break;
								}
								else {
									System.out.println();
									System.out.println("Please enter a valid choice");
								}
							}while(s3 != 0);
                        }
                        break;
                    }
                case 4:
                    {
                        s4 = 1;
						System.out.println();
                        System.out.println("----------------------------------------------------------------------------------------");
                        System.out.println("                               ** LABORATORY SECTION **");
                        System.out.println("----------------------------------------------------------------------------------------");
                        while (s4 == 1)
                        {
                            System.out.println("1.Add New Entry \n2.Existing Laboratories List");
							System.out.println();
							System.out.print("Enter your choice: ");
							c1 = input.nextInt();
							System.out.println();
                            switch (c1)
                            {
                                case 1:
                                    {
                                        l[count4].new_feci();
                                        count4++;
                                        break;
                                    }
                                case 2:
                                    {
                                        System.out.println("--------------------------------------------------------------------------------");
                                        System.out.println("  Facilities\t\t\t\t  Cost");
                                        System.out.println("--------------------------------------------------------------------------------");
                                        for (j = 0; j < count4; j++) {
                                            l[j].faci_list();
                                        }
                                        break;
                                    }
								default:
								{
									System.out.println("You entered a Invalid choice!");
								}
                            }
                            do 
							{
								System.out.print("\nPress 1 to return to the previous menu or 0 for the main menu: ");
								s4 = input.nextInt();
								System.out.println();
								if(s4 == 1 || s4 == 0) {
									break;
								}
								else {
									System.out.println();
									System.out.println("Please enter a valid choice");
								}
							}while(s4 != 0);
                        }
                        break;
                    }
                case 5:
                    {
                        s5 = 1;
						System.out.println();
                        System.out.println("----------------------------------------------------------------------------------------");
                        System.out.println("                               ** HOSPITAL FACILITY SECTION **");
                        System.out.println("----------------------------------------------------------------------------------------");
                        while (s5 == 1)
                        {
                            System.out.println("1.Add New Facility\n2.Existing Fecilities List");
							System.out.println();
							System.out.print("Enter your choice: ");
                            c1 = input.nextInt();
							System.out.println();
                            switch (c1)
                            {
                                case 1:
                                    {
                                        f[count5].add_faci();
										count5++;
                                        break;
                                    }
                                case 2:
                                    {
                                        System.out.println("--------------------------------------------------------------------------------");
                                        System.out.println("  Hospital FACILITY\t\t\t\t  Helpline No.");
                                        System.out.println("--------------------------------------------------------------------------------");
                                        for (j = 0; j < count5; j++) {
                                            f[j].show_faci();
                                        }
                                        break;
                                    }
								default:
								{
									System.out.println("You entered a Invalid choice!");
								}
                            }
                            do 
							{
								System.out.print("\nPress 1 to return to the previous menu or 0 for the main menu: ");
								s5 = input.nextInt();
								System.out.println();
								if(s5 == 1 || s5 == 0) {
									break;
								}
								else {
									System.out.println();
									System.out.println("Please enter a valid choice");
								}
							}while(s5 != 0);
                        }
                        break;
                    }
                case 6:
                    {
                        s6 = 1;
						System.out.println();
                        System.out.println("----------------------------------------------------------------------------------------");
                        System.out.println("                                ** STAFF SECTION **");
                        System.out.println("----------------------------------------------------------------------------------------");
                        while (s6 == 1)
                        {
                            String a = "Nurse", b = "Worker", c = "Security";
                            System.out.println("1.Add New Entry \n2.Existing Nurses List\n3.Existing Workers List \n4.Existing Security List");
                            System.out.println();
                            System.out.print("Enter your choice: ");
                            c1 = input.nextInt();
							System.out.println();
                            switch (c1)
                            {
                                case 1:
                                    {
                                        s[count6].new_staff(s, count6);
										count6++;
                                        break;
                                    }
                                case 2:
                                    {
                                        System.out.println("--------------------------------------------------------------------------------");
                                        System.out.println("id  \t   Name \t     Desigination\t   Gender \t    Salary");
                                        System.out.println("--------------------------------------------------------------------------------");
                                        for (j = 0; j < count6; j++)
                                        {
                                            if (a.equalsIgnoreCase(s[j].s_desg))
                                                s[j].staff_info();
                                        }
                                        break;
                                    }
                                case 3:
                                    {
                                        System.out.println("--------------------------------------------------------------------------------");
                                        System.out.println("id  \t   Name \t     Desigination\t   Gender \t    Salary");
                                        System.out.println("--------------------------------------------------------------------------------");
                                        for (j = 0; j < count6; j++)
                                        {
                                            if (b.equalsIgnoreCase(s[j].s_desg))
                                                s[j].staff_info();
                                        }
                                        break;
                                    }
                                case 4:
                                    {
                                        System.out.println("--------------------------------------------------------------------------------");
                                        System.out.println("id  \t   Name \t     Desigination\t   Gender \t    Salary");
                                        System.out.println("--------------------------------------------------------------------------------");
                                        for (j = 0; j < count6; j++)
                                        {
                                           if (c.equalsIgnoreCase(s[j].s_desg))
                                                s[j].staff_info();
                                        }
                                        break;
                                    }
								default:
								{
									System.out.println("You entered a Invalid choice");
								}
                            }
                            do 
							{
								System.out.print("\nPress 1 to return to the previous menu or 0 for the main menu: ");
								s6 = input.nextInt();
								System.out.println();
								if(s6 == 1 || s6 == 0) {
									break;
								}
								else {
									System.out.println();
									System.out.println("Please enter a valid choice");
								}
							}while(s6 != 0);
                        }
                        break;
                    }
				case 7:
					{
						System.out.println();
						System.out.println("Exiting the Hospital Management System.....\n");
						System.out.println("               **** Thank You ****");
						status = 1;
						break;
					}
				default:
                {
					System.out.println();
                    System.out.println("You Have Enter Wrong Choice!!!\n");
                    System.out.println("Please Enter valid choice");
					status = 0;
                }
            }
        }
        input.close();
    }
}