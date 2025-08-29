package org.example.collection;

public class SingltonClass {
    private static SingltonClass singltonClass;
    private SingltonClass(){}
    public static SingltonClass getInstance(){
        if(singltonClass == null){
           synchronized (SingltonClass.class){
               if(singltonClass ==null)
                   singltonClass = new SingltonClass();
           }
        }
        return singltonClass;
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println(SingltonClass.getInstance());
        Thread.sleep(1000);
        System.out.println(SingltonClass.getInstance());
        System.out.println(SingltonClass.getInstance());
        System.out.println(SingltonClass.getInstance());
        System.out.println(SingltonClass.getInstance());
    }
}
