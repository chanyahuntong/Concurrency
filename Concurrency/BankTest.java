import java.util.ArrayList;

public class BankTest {
    public static void main(String[] args) {
        BankAccount g = new BankAccount() ;
        ArrayList<Thread> t = new ArrayList<>();
        int NUM_DEPOSITOR = 2 ;
        int NUM_WITHDRAW = 1 ;
        int VALUE = 100 ;
        int ROUND = 10000 ;

        //สร้างคนฝาก
        for(int i = 0 ; i < NUM_DEPOSITOR ; i++ ){
            Thread x = new Thread(new Depositor(g, VALUE, ROUND));
            t.add(x) ;
        }

        //สร้างคนถอน
        for(int i = 0 ; i < NUM_WITHDRAW ; i++ ){
            Thread y = new Thread(new Withdraw(g, VALUE, ROUND));
            t.add(y) ;
        }

        //สั่งทำงาน
        for(Thread thread : t ){
            thread.start();
        }
        
        //ทำงานจนเสร็จ
        try {
            for(Thread thread : t ){
                thread.join() ;
            }
        } catch (Exception e) {
            System.out.println(e) ;
        }

        System.out.println("Expected value : " + ((NUM_DEPOSITOR*VALUE*ROUND)-(NUM_WITHDRAW *VALUE*ROUND))) ;
        System.out.println("Real value : " + g.getBlance()) ;

    }
    
}
