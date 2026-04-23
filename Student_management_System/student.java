
import java.io.*;
import java.util.*;
public class student {
	static Scanner sc = new Scanner(System.in);
	 public static void main(String...vetri) {
           File f=new File("filehandle.txt");
	        while(true){
	            System.out.println("Welcome to Student Management System...");
	            System.out.println("Enter the below option number...");
	            System.out.println("1 -> Add student");
	            System.out.println("2 -> View all student");
	            System.out.println("3 -> delete a student with ID");
	            System.out.println("4 -> Update a student with ID");
	            System.out.println("5 -> Search student with ID");
	            System.out.println("6 -> Exit");

	            int option = sc.nextInt();

	            switch (option) {
	                case 1:
	                    addStudent();
	                    break;
	                case 2:
	                    viewStudent();
	                    break;
	                case 3:
	                    deleteStudent();
	                    break;
	                case 4:
	                    updateStudent();
	                    break;
	                case 5:
	                    searchStudent();
	                    break;
	                case 6:
	                    System.exit(0);
	                default:
	                    System.out.println("Invalid Choice try again...");
	                    break;
	            }
	        }
	    }
        public static void addStudent() {
	          System.out.println("Enter the Id:");
              int id=sc.nextInt();
              System.out.println("Enter the name:");
              String name=sc.next();
              System.out.println("Enter Email:");
              String mail=sc.next();
                try {
                    FileWriter fw=new FileWriter("filehandle.txt",true);
                    fw.write(id+","+name+","+mail+"\n");
                    fw.close();

                } catch (Exception e) {      
                }
	    }
         public static void viewStudent() {
              try {
                BufferedReader bf=new BufferedReader(new FileReader("filehandle.txt"));
                String line;
                while((line=bf.readLine())!=null){
                    String str[]=line.split(",");
                    System.out.println(line+" ");
                }
            } catch (Exception e) {
            } 
	    }
         public static void deleteStudent() {
            System.out.println("Enter Id :");
            String id=sc.next();
            int flag = 0;
             try {
                File fw=new File("filehandle.txt");
                File ft=new File("temp.txt");
                BufferedReader bf=new BufferedReader(new FileReader("filehandle.txt"));
                BufferedWriter bw=new BufferedWriter(new FileWriter("temp.txt"));
                String line;
                while((line=bf.readLine())!=null){
                   String str[]=line.split(",");
                if (str[0].equals(id)) {
                  flag=1;
                    continue; 
                 }
                  bw.write(line);
                  bw.newLine();
                }

                   bf.close();
                   bw.close();
                    if (flag == 1) {
            fw.delete();
            ft.renameTo(fw);
            System.out.println("Student Deleted Successfully");
           } else {
            ft.delete();
            System.out.println("Student Not Found");
          }

           } catch (Exception e) {

            }
	    }
	    public static void updateStudent() {

             System.out.println("Enter Id :");
             String id=sc.next();
             File fw=new File("filehandle.txt");
            File ft=new File("temp.txt");
            int flag=0;    
	          try {
                
                BufferedReader bf=new BufferedReader(new FileReader("filehandle.txt"));
                BufferedWriter bw=new BufferedWriter(new FileWriter("temp.txt"));
                String line;
                
                while((line=bf.readLine())!=null){
                   String str[]=line.split(",");
                   if(str[0].equals(id)){
                    flag=1;


                    System.out.println("Enter the new id:");
                    String nid=sc.next();
                    System.out.println("Enter The new Name:");
                    String name=sc.next();
                    System.out.println("Enter the new Mail:");
                    String mail=sc.next();

                    bw.write(nid+","+name+","+mail);
                    bw.newLine();
               }
               else{
                bw.write(line);
                bw.newLine();
               }
                }
                bw.close();
                bf.close();

                if(flag==1){

                    fw.delete();
                    ft.renameTo(fw);
                    System.out.println("Student Updated");
                }
                else{
                    
                    ft.delete();
                    System.out.println("Student Not Found");
    
                }
            } catch (Exception e) {
            }
	    }
	    public static void searchStudent() {
	        System.out.println("Enter the student ID to Search...");
	        String id=sc.next();
	        try {
	        	BufferedReader bf=new BufferedReader(new FileReader("filehandle.txt"));
	        	String line;
	        	int flag=0;
	        	while((line=bf.readLine())!=null) {
	        		String str[]=line.split(",");
                    if(str[0].equals(id)){
                        System.out.println("Student Found");
                        System.out.println("id:"+str[0]+"\n name: "+str[1]+"\nEmail: "+str[2]);
                        flag=1;
                    }
	        	}
                if(flag==0){ 
                    System.out.println("Student Not Found");
                }
                bf.close();
	        }
            catch(Exception e){

            }
	    }       
	}