package ru.demo.runnablethread;

public class ThreadDemo {
    public static void main(String[] args) {
        System.out.println("Главный поток запущен");
        for (int j = 1; j < 10; j++) {
            new NewThread(j); // Создание анонимного объекта класса NewThread
            }
        for (int i = 100; i > 90; i--) {
            System.out.println(i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Главный поток прерван");
            }
        }
        System.out.println("Главный поток завершен");
    }
}

class NewThread implements Runnable {
    //Ссылка на объект потока
    Thread thread;

    public NewThread(int j) {
        // Создание объекта потока
        thread = new Thread(this, " Новый поток № " +j+ " ");
        System.out.println(thread);
        // Запуск потока
        thread.start();
    }

    @Override
    public void run() {
        System.out.println("Дочерний поток запущен");
        for (int i = 5; i > 0; i--) {
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Дочерний поток прерван");
            }
        }
        System.out.println("Дочерний поток завершен");
    }
}