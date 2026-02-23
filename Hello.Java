class Hello 
{
    public static void main(String args[]) 
    {
        System.out.println("Hello World");
        int a = 257;
        byte b = (byte) a; // Explicit casting

        float k = 5.6f;
        int t = (int) k;
        System.out.println(t);

        int x = 10;
        int y = 30;

        int result = x * y;
        System.out.println(result); // type promotions
    }
}