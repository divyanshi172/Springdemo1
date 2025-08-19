package main;

import Services.Divyanshi;
import Services.Dost1;
import Services.Dost2;
import Services.Dost3;
// this controller class work like ioc (inversion of control) which is a tool for the creation or management of the object
//this manages and select which to use and which to not the work of controller is done by the spring itself
public class Controler {
public static void main(String args[]) {
	Divyanshi obj=new Divyanshi();//object creation of class which is used to access  the methods of dost1,dost2,dost3 without  using
	//the object of these classes this is called as (TARGET OBJECT/CLASS)
	Dost1 d1=new Dost1();//object creation of class dost1
	
	Dost2 d2=new Dost2();//object creation of class dost2
	Dost3 d3=new Dost3();//object creation of class dost3
	obj.setObj1(d1); 
//	obj.setObj1(d2);
//	obj.setObj1(d3);
	
	
//	boolean s=obj.something(67.0);
//	System.out.print(s);
}
}
