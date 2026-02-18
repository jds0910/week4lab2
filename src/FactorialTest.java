public class FactorialTest {

    public static void main(String[] args) {
        int n = 20;
        int iterations = 1000000;
        StopWatch timer = new StopWatch();

        timer.start();
        for (int i = 0; i < iterations; i++) {
            MathTool.factorialRecursive(n);
        }
        timer.stop();
        long recursiveTime = timer.getElapsedTime();
        System.out.println("recursion time: " + recursiveTime + " ms");

        timer.start();
        for (int i = 0; i < iterations; i++) {
            MathTool.factorialIterative(n);
        }
        timer.stop();
        long iterativeTime = timer.getElapsedTime();
        System.out.println("iteration time: " + iterativeTime + " ms");
    }
}