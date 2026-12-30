package chapter5.oop.good;

public class FlexibleCompanyDemo {
    public static void main(String[] args) {
    	//Cannot instantiate the type Employee
    	//Employee e = new Employee();
    	
    	//Poly + morphism ( 다양한 + 변형(변신) )  
        Employee mereClerk1 = new MereClerk("철수", 100);
        Employee mereClerk2 = new MereClerk("영희", 100);
        Employee manager = new Manager("홍길동", 200);
        
        //Heterogeneous Collection
        Employee[] emps = new Employee[3];
        emps[0] = new MereClerk("철수", 100);
        emps[1] = new MereClerk("영희", 100);
        emps[2] = new Manager("홍길동", 200);
        
        System.out.println("현재 월급입니다.");
        for(Employee emp : emps) {
        	
        }
        
        System.out.println(mereClerk1.getName() + "의 현재 월급은 " + mereClerk1.getSalary() + " 만원 입니다.");
        System.out.println(mereClerk2.getName() + "의 현재 월급은 " + mereClerk2.getSalary() + " 만원 입니다.");
        System.out.println(manager.getName() + "의 현재 월급은 " + manager.getSalary() + " 만원 입니다.");

        System.out.println("");
        
        
        System.out.println("올린 후의 월급입니다.");
        
        mereClerk1.manageSalary(10);
        System.out.println(mereClerk1.getName() + "의 현재 월급은 " + mereClerk1.getSalary() + " 만원 입니다.");
        
        mereClerk2.manageSalary(10);
        System.out.println(mereClerk2.getName() + "의 현재 월급은 " + mereClerk2.getSalary() + " 만원 입니다.");
        
        manager.manageSalary(10);
        System.out.println(manager.getName() + "의 현재 월급은 " + manager.getSalary() + " 만원 입니다.");
        
   }
}

