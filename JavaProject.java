/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.javaproject;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.InputMismatchException;



class Student{
    private String name, id;
    private int course;
    public String returnName()          {return name;}
    public void inputName(String name)  {this.name = name;}
    public String returnId()            {return id;}
    public void inputId(String id)      {this.id = id;}
    public int returnCourse()           {return course;}
    public void inputCourse(int course) {this.course = course;}
}
public class JavaProject {
    
    public static void main(String[] args) {
        Scanner mainScan = new Scanner(System.in);
        boolean loop = true;
        int count = 0;
        System.out.println("Hello User! Enter student count: ");
        while(loop)
        {
            try
            {
                count = mainScan.nextInt();
            }
            catch(InputMismatchException e)
            {
                System.out.println("Error, only integer input!");
                mainScan.next(); 
                continue;
            }
            loop = false;
        }
        mainScan.nextLine();  
        loop = true;
        int intTemp = 0;
        String strTemp;
        Student[] group = new Student[count];
        for (int i = 0; i < group.length; i++)
        {
            group[i] = new Student();
            System.out.println("Input student number " + (i + 1) + "'s id, name and course. Press Enter after each input.");
            System.out.println("ID: ");
            strTemp = mainScan.nextLine(); 
            group[i].inputId(strTemp);
            System.out.println("Name: ");
            strTemp = mainScan.nextLine(); 
            group[i].inputName(strTemp);
            while(loop)
            {
                System.out.println("Course: ");
                try
                {
                    intTemp = mainScan.nextInt();
                }
                catch(InputMismatchException exce)
                {
                    System.out.println("Error, only integer input!");
                    mainScan.next();
                    continue;
                }
                loop = false;
            }
            mainScan.nextLine();
            loop = true;
            group[i].inputCourse(intTemp);
        }
        Pattern pattern;
        Matcher matcher;
        while(true)
        {
            count = 0;
            System.out.println("Select function, type:");
            System.out.println("1 - Search by Id;");
            System.out.println("2 - Search by Name;");
            System.out.println("3 - Search by Course;");
            System.out.println("Anything else - End program");
            intTemp = mainScan.nextInt();
            mainScan.nextLine();
            switch(intTemp)
            {
                case 1:
                    System.out.println("Input full or part of id, then press Enter:");
                    strTemp = mainScan.nextLine();
                    pattern = Pattern.compile(strTemp, Pattern.LITERAL);
                    System.out.println("Matches for sequence '" + strTemp + "' in id found:");
                    for (int i = 0; i < group.length; i++) 
                    {
                        matcher = pattern.matcher(group[i].returnId());
                        if (matcher.find())
                        {
                            count++;
                            System.out.println("Id: " + group[i].returnId() + " Name: " + group[i].returnName() + " Course: " + group[i].returnCourse());
                        }
                    }
                    if (count == 0)
                    {
                        System.out.println("none");
                    }
                    else
                    {
                        System.out.println("Count: " + count);
                    }
                    break;
                case 2:
                    System.out.println("Input keyword for name search, the press Enter (CASE-SENSITIVE):");
                    strTemp = mainScan.nextLine();
                    pattern = Pattern.compile(strTemp, Pattern.LITERAL);
                    System.out.println("Matches in keyword: '" + strTemp + "' in name found:");
                    for (int i = 0; i < group.length; i++)
                    {
                        matcher = pattern.matcher(group[i].returnName());
                        if (matcher.find())
                        {
                            count++;
                            System.out.println("Name: " + group[i].returnName() + " Id: " + group[i].returnId() + " Course " + group[i].returnCourse());
                        }
                    }
                    if (count == 0)
                    {
                        System.out.println("none");
                    }
                    else
                    {
                        System.out.println("Count: " + count);
                    }
                    break;
                case 3:
                    while(loop)
                    {
                        System.out.println("Input course number, then press Enter:");
                        try
                        {
                            intTemp = mainScan.nextInt();
                        }
                        catch(InputMismatchException exeption)
                        {
                            System.out.println("Error, only integer input!");
                            mainScan.next();
                            continue;
                        }
                        loop = false;
                    }
                    mainScan.nextLine();
                    loop = true;
                    System.out.println("Matches for course: '" + intTemp + "' found:");
                    for (int i = 0; i < group.length; i++)
                    {
                        if (intTemp == group[i].returnCourse())
                        {
                            count++;
                            System.out.println("Course: " + group[i].returnCourse() + " Id: " + group[i].returnId() + " Name: " + group[i].returnName());
                        }
                    }
                    if (count == 0)
                    {
                        System.out.println("none");
                    }
                    else
                    {
                        System.out.println("Count: " + count);
                    }
                    break;
                default: mainScan.close(); System.exit(0);
            }
        }
    }
}
