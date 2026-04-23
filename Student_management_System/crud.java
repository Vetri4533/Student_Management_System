
import java.io.*;
import java.util.*;
public class crud {
	static Scanner sc = new Scanner(System.in);
	 public static void main(String...args) {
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
                    String str[]=line.split(" ");
                    System.out.println(line+" ");
                }
            } catch (Exception e) {
            } 
	    }
         public static void deleteStudent() {
            System.out.println("Enter Id :");
            String id=sc.next();
             try {
                File fw=new File("filehandle.txt");
                File ft=new File("temp.txt");
                BufferedReader bf=new BufferedReader(new FileReader("filehandle.txt"));
                BufferedWriter bw=new BufferedWriter(new FileWriter("temp.txt"));
                String line;
                while((line=bf.readLine())!=null){
                   String str[]=line.split(",");
                   if(str[0].equals(id))
                   {
                    System.out.println(id+" is deleted");
                    bw.write(line);
                   }
                   bf.close();
                   bw.renameTo();

                  
                   
                }
            } 
            catch (Exception e) {

            }
	    }
	    public static void updateStudent() {
             System.out.println("Enter Id :");
             String id=sc.next();
             File fw=new File("filehandle.txt");
            File ft=new File("temp.txt");
	          try {
                 
                BufferedReader bf=new BufferedReader(new FileReader("filehandle.txt"));
                BufferedWriter bw=new BufferedWriter(new FileWriter("temp.txt"));
                String line;
                boolean found=false;
                while((line=bf.readLine())!=null){
                   String str[]=line.split(",");
                   if(str[0].equals(id)){
                     System.out.println(id+" is deleted");
                     found=true;
                   }
                   else{
                       bw.write(line);
                       bw.newLine();
                   }
                }
                if(found){
                    fw.delete();
                    ft.renameTo(fw);

                }
                bf.close();
                bw.close();
                
            } 
            catch (Exception e) {

            }
	    }
	    public static void updateStudent() {
             System.out.println("Enter Id :");
             String id=sc.next();
             
	          try {

                BufferedReader bf=new BufferedReader(new FileReader("filehandle.txt"));
                BufferedWriter bw=new BufferedWriter(new FileWriter("temp.txt"));
                String line;
                while((line=bf.readLine())!=null){
                   String str[]=line.split(",");
                   if(str[0].equals(id)){
                     System.out.println(id+" is deleted");
                      bw.write(id+"is deleted");
               }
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

                }
	        }
            catch(Exception e){
            };
	    }       
	}