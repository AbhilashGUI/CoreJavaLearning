package CentricToAll13.Multithreading.Threads;

public class Lab246 {

    public static void main(String[] args)
    {

        Employee employee1=new Employee();
        employee1.start();

        Employee employee2=new Employee();
        employee2.start();

        for (int i=0;i<5;i++)
        {
            System.out.println(Thread.currentThread().getName());

        }
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}

class Employee extends Thread{


    public void run()
    {
        for (int i=0;i<5;i++)
        {
            System.out.println(Thread.currentThread().getName());

        }
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}