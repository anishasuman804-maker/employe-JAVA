class employe
{
    int emp;
    String name;
    float sal;
    
    employe(){
        System.out.println("*******");
        emp = 101;
        name = "Anisha";
        sal = 5000f;
    }
    void displayDetails(){
        System.out.println(emp + " | " +name+ " | " +sal);
    }
}

class Main
{
    public static void main(String[] args)
    {
        employe E1 = new employe();
        employe E2 = new employe();
        employe E3 = new employe();

        E1.displayDetails();
        E2.displayDetails();
        E3.displayDetails();
    }
}