class  EmployeeInformation{
    static int      employeeId       =101;
    static char     employeeGroup    ='A'; 
    static String   companyName      ="ABCD LTD";
    static String   employeeName     ="Nishkanta Nayak";
    static String   employeeDob      ="20thFeb2000";
    static char     employeeGender   ='M';
    static double   employeeSalary   = 15000.00;
    static long     employeeNumber   =7735102237L;
    static String   employeeEmail    ="Nishkanta@123@gmail.com";
    static boolean  isFresher        =false;
 
    public static void main(String[]args){
         System.out.println("=======EMPLOYEE-INFORMATION=======");
         System.out.println("Employee-Id:"+employeeId);
         System.out.println("Eployee-Group:"+employeeGroup);
         System.out.println("Company-Name:"+companyName);
         System.out.println("NAME:"+employeeName);
         System.out.println("DOB:"+employeeDob);
         System.out.println("Gender:"+employeeGender);
         System.out.println("Salary:"+employeeSalary);
         System.out.println("Number:"+employeeNumber);
         System.out.println("Email:"+employeeEmail);
         System.out.println("Fresher:"+isFresher);
   }
}