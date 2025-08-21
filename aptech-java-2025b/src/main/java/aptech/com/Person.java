package aptech.com;

public class Person {
    public long id;
     private String first_name;
    public String last_name;
    private int age;
    public Gender gender;

    public Person(long id, String fName, String last_name,int age, Gender gender){
        this.id = id;
        this.first_name =  fName;
        this.last_name = last_name;
        this.age = age;
        this.gender =  gender;
    }
//    public Person(){}

    public void setFirst_name(String first_name){
        this.first_name = first_name;
    }

    public String getFirst_name(){
        return first_name;
    }

    //set age
    public void setAge(int age){
        this.age = age;
    }

    public int getAge(){
        return age;
    }
    //DISPLAY
    public String user_Details(){
        return "*****Full Details****\n" +
                "Id: "+id +"\n"+
                "Full Name: "+first_name+" "+last_name+"\n"+
                "Age: "+age+"\n"+
                "Gender: "+gender;




    }
}
