class HospitalRegistration {

    static String patientName = "Ram";
    static int age = 22;
    static String gender = "Male";
    static long mobileNo = 9353517203L;
    static String bloodGroup = "O+";
    static String disease = "Fever";
    static String doctorName = "Dr. Rajesh";
    static String appointmentDate = "20-06-2026";

    public static void main(String hospital[]) {

        System.out.println("The patient name is " + patientName);
        System.out.println("The age is " + age);
        System.out.println("The gender is " + gender);
        System.out.println("The mobile number is " + mobileNo);
        System.out.println("The blood group is " + bloodGroup);
        System.out.println("The disease is " + disease);
        System.out.println("The doctor name is " + doctorName);
        System.out.println("The appointment date is " + appointmentDate);

        System.out.println("==================================================");
        System.out.println("The updated data is");

        patientName = "Shyam";
        age = 25;
        bloodGroup = "B+";
        disease = "Cold";
        doctorName = "Dr. ram ";
        appointmentDate = "25-06-2026";

        System.out.println("The patient name is " + patientName);
        System.out.println("The age is " + age);
        System.out.println("The gender is " + gender);
        System.out.println("The mobile number is " + mobileNo);
        System.out.println("The blood group is " + bloodGroup);
        System.out.println("The disease is " + disease);
        System.out.println("The doctor name is " + doctorName);
        System.out.println("The appointment date is " + appointmentDate);
    }
}