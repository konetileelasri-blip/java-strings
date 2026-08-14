public class Strings {
    public static void main(String[] args) {

        String firstName = "John";
        String lastName = "Doe";

        
        String fullName = firstName + " " + lastName;

        System.out.println("Full Name: " + fullName);

  
        System.out.println("Length: " + fullName.length());

        
        System.out.println("Uppercase: " + fullName.toUpperCase());

        
        System.out.println("Lowercase: " + fullName.toLowerCase());

  
        System.out.println("First Character: " + fullName.charAt(0));

        
        System.out.println("Contains John: " + fullName.contains("John"));
    }
}
