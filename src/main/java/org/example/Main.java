package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int []a={10,20,30,40};
        for(int ele:a){
            System.out.println(ele);
        }
        String name="sachin";
        int count=name.toUpperCase().length();
        System.out.println("The length of the string is :: "+count);
        StringBuffer sb=new StringBuffer("virathohli");
        int length=sb.append("INDRCB").reverse().length();
        System.out.println(length);

    }
}