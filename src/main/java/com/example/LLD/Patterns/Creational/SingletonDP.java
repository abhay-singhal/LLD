package com.example.LLD.Patterns.Creational;

public class SingletonDP {

    public static void main(String[] args) {
        SingletonST s = SingletonST.getInstance("Hello");
        SingletonST s1 = SingletonST.getInstance("World");
        System.out.println(s.value);
        System.out.println(s1.value);
    }

    public static final class SingletonST{
        private static SingletonST instance;
        public String value;

        private SingletonST(String value){
            try{
                Thread.sleep(1000);
            }
            catch (InterruptedException e){
                e.printStackTrace();
            }
            this.value = value;
        }


        public static SingletonST getInstance(String value){
            if(instance == null)
                instance = new SingletonST(value);
            return instance;
        }
    }
    // JVM loads classes in thread safe manner best option but values are mena tot be static
    // JVM initializes class once but object creation happens all the times
    public static final class BillPughInit{
        final String value;
        private BillPughInit(){
            this.value = "STATIC VALUE";
        }

        private static class Holder{
            private static final BillPughInit INSTANCE = new BillPughInit();
        }
        public static BillPughInit getInstance(String value){
            return Holder.INSTANCE;
        }
    }

    enum ESingleton{
        INSTANCE;
        public void doWork(){
            System.out.println("Hello");
        }
    }
}
