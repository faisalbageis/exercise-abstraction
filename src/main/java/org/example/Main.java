package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//q1========================================================
        //testing the book class=======================

        System.out.println("Book class test: ");
        Book b1=new Book("got",200,"george");
        Book b2 = new Book("Math",50,"mohammed");
        Book b3 =new Book();
        b3.setPrice(300);
        b3.setAuthor("ali");
        b3.setName("java");


        System.out.println("book 1 :");
        System.out.println("author : "+b1.getAuthor()+"  name : "+b1.getName()+" price before dicount : "+b1.getPrice() +
                " price after Discount : " + b1.getDiscount());
        System.out.println("book 2 :");
        System.out.println("author : "+b2.getAuthor()+"  name : "+b2.getName()+" price before dicount : "+b2.getPrice() +
                " price after Discount : " + b2.getDiscount());

        System.out.println("book 3: ");
        System.out.println("author : "+b3.getAuthor()+"  name : "+b3.getName()+" price before dicount : "+b3.getPrice() +
                " price after Discount : " + b3.getDiscount());

        System.out.println("========================================================================================");
//testing movie class =============================================================================
        System.out.println("Movie class test: ");


        Movie m1 = new Movie();
        Movie m2= new Movie("The Shawshank Redemption",250," Frank Darabont");
        Movie m3 = new Movie("Django",200,"Tarantino");

        m1.setDirector("Martin Scorsese");
        m1.setName("Goodfellas");
        m1.setPrice(100);
        System.out.println("Movie  1 :");
        System.out.println("director : "+m1.getDirector()+"  name : "+m1.getName()+" price before dicount : "+m1.getPrice() +
                " price after Discount : " + m1.getDiscount());
        System.out.println("Movie 2 :");
        System.out.println("director : "+m2.getDirector()+"  name : "+m2.getName()+" price before dicount : "+m2.getPrice() +
                " price after Discount : " + m2.getDiscount());

        System.out.println("Movie 3: ");
        System.out.println("director : "+m3.getDirector()+"  name : "+m3.getName()+" price before dicount : "+m3.getPrice() +
                " price after Discount : " + m3.getDiscount());

        System.out.println("=====================================================================");

//q2.=================================================================================================
        System.out.println("movablePoint class test: ");
        Scanner scanner = new Scanner(System.in);
        boolean a =true;
    while(a) {
        System.out.print("enter y : ");
        int y = scanner.nextInt();

        System.out.print("enter x :");
        int x = scanner.nextInt();

        System.out.println("enter the ySpeed : ");
        int ySpeed=scanner.nextInt();

        System.out.println("enter the xSpeed : ");
        int xSpeed =scanner.nextInt();

        MovablePoint mv1 = new MovablePoint(x,y,xSpeed,ySpeed);

        while (true) {
            System.out.println("===============================");
            System.out.println("1.moveUp");
            System.out.println("2.moveDown");
            System.out.println("3.moveLeft");
            System.out.println("4.moveRight");
            System.out.println("5.exit");
            System.out.println("===============================");
            System.out.print("enter your choice : ");
            int choice = scanner.nextInt();

            if(choice==1){
                mv1.moveUp();
                System.out.println("new y =  "+mv1.getY()+"new x = "+mv1.getX());
            } else if (choice==2) {
                mv1.moveDown();
                System.out.println("new y =  "+mv1.getY()+"new x = "+mv1.getX());
            } else if (choice==3) {
                mv1.moveLeft();
                System.out.println("new y =  "+mv1.getY()+"new x = "+mv1.getX());
            } else if (choice==4) {
                mv1.moveRight();
                System.out.println("new y =  "+mv1.getY()+"new x = "+mv1.getX());
            } else if (choice==5) {
                break;
            }
        }
        System.out.print("do you want to continue (true / false) ");
        a = scanner.nextBoolean();

    }
    }
}