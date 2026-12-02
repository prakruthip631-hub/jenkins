public class AppTest {
    public static void main(String[] args) {
        int a=30;
        int b=20;
        int sum=a+b;
        System.out.println("Testing Java Application");
        System.out.println("value of a:"+a);
        System.out.println("value of a:"+b);
        System.out.println("calculated sum:"+sum);
        if(sum==30){
            System.out.println("test passed");
            
    }
else{
    throw new RuntimeException("test failed");
}
    }
}

