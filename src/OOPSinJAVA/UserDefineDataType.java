package OOPSinJAVA;

public class UserDefineDataType {


    public static void main(String[] args) {

        student s1 = new student("ram",55,99.99);
        student s2 = new student("shyam",22,88.00);
        student s3 = new student("karan",34,77.7);
        System.out.println(s1.noOfStudent);
        System.out.println(s2.noOfStudent);
        System.out.println(s3.noOfStudent);
    }
}
