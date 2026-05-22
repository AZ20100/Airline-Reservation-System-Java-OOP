package java_project.thems;

public class Println {
    public static void blackText(String s){
        System.out.println("\u001B[30m"+ s +"\u001B[0m");
    }
    public static void redText(String s){
        System.out.println("\u001B[31m"+s +"\u001B[0m");
    }
    public static void greenText(String s){
        System.out.println("\u001B[32m"+s +"\u001B[0m");
    }
    public static void yellowText(String s){
        System.out.println("\u001B[33m"+s +"\u001B[0m");
    }
    public static void blueText(String s){
        System.out.println("\u001B[34m"+s +"\u001B[0m");
    }
    public static void purpleText(String s){
        System.out.println("\u001B[35m"+s +"\u001B[0m");
    }
    public static void cyanText(String s){
        System.out.println("\u001B[36m"+s +"\u001B[0m");
    }
    public static void whiteText(String s){
        System.out.println("\u001B[37m"+s +"\u001B[0m");
    }


}
