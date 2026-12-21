

import java.util.concurrent.CountDownLatch;

public class CountDownLatchDemo {

    public static void main(String[] args)
            throws InterruptedException {

        CountDownLatch latch = new CountDownLatch(3);

        for (int i = 1; i <= 3; i++) {

            int serviceId = i;

            new Thread(() -> {

                System.out.println(
                        "Service " + serviceId + " initialized"
                );

                latch.countDown();

            }).start();
        }

        latch.await();

        System.out.println("All services are ready");
    }
}