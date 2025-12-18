package by.sergey.belyakov;


public class App 
{
    public static void main( String[] args ) {

        System.out.println("\n" + "Проверяем работу классического StringBuilder");

        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Hello");
        stringBuilder.append("World");
        stringBuilder.append("!");
        System.out.println(stringBuilder.toString());

        System.out.println("===========================================");
        System.out.println("Проверяем работу моего MyStringBuilder");

        MyStringBuilder myStringBuilder = new MyStringBuilder();
        myStringBuilder.append("Hello");
        myStringBuilder.append("World");
        myStringBuilder.append("!");
        System.out.println(myStringBuilder.toString());
        System.out.println(myStringBuilder.undo());
        System.out.println(myStringBuilder.undo());
        System.out.println(myStringBuilder.toString());

    }
}
