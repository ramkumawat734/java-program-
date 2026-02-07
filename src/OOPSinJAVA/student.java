package OOPSinJAVA;

public class student {
    String name ;
    int roll;
    double per;
   //. final  String  schoolName = "ssgm";
    static   int noOfStudent;

    public  student(String name, int roll, double per){
       this. name = name;
      this. roll =roll;
      this.  per = per;
      noOfStudent++;
    }



    public  void  setRoll(int rl){
        roll =rl;
    }
    public  int getRoll(){
        return roll;
    }
    }

