package com.multithreading.concurrency;

import java.util.concurrent.RecursiveTask;
import java.util.concurrent.ForkJoinPool;

class SumTask extends RecursiveTask<Long> {

    private final int[] numbers;
    private final int start;
    private final int end;

    public SumTask(int[] numbers, int start, int end) {
        this.numbers = numbers;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {

        if (end - start <= 3) {

            long sum = 0;

            for (int i = start; i < end; i++) {
                sum += numbers[i];
            }

            return sum;
        }

        int middle = (start + end) / 2;

        SumTask left = new SumTask(numbers, start, middle);
        SumTask right = new SumTask(numbers, middle, end);

        left.fork();

        long rightResult = right.compute();

        long leftResult = left.join();

        return leftResult + rightResult;
    }
}

public class ForkJoinDemo {

    public static void main(String[] args) {

        int[] numbers = {
                10, 20, 30, 40, 50, 60, 70, 80
        };

        ForkJoinPool pool = new ForkJoinPool();

        SumTask task = new SumTask(
                numbers, 0, numbers.length
        );

        long result = pool.invoke(task);

        System.out.println("Total sum: " + result);

        pool.shutdown();
    }
}