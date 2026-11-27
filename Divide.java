public class Divide{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        try{
            System.out.println("Enter Two Numbers: ");
            int x  = sc.nextInt();
            int y  = sc.nextInt();
            
            int z = x/y;
            System.out.println(x + " / " + y + " = " + z);
        }
        catch(ArithmeticException ex){
            System.out.println("==== Catch Block ====");
            System.out.println(ex.toString());
        }
        finally{
            System.out.println("==== Finally Block ====");
            System.out.println("Application Designed and Developed by");
            System.out.println("Aidah Afseen Shezma");
            sc.close();
        }
        
        System.out.println("Done!");
    }
}
