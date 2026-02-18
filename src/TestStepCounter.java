public class TestStepCounter {
    public static void main(String[] args) {
        StepCounter userA = new StepCounter();
        StepCounter userB = new StepCounter();

        System.out.println("Initial global steps: " + StepCounter.getTotalStepsAllUsers());

        userA.walk(500);
        System.out.println("\nUser A walks 500 steps.");
        System.out.println("User A individual steps: " + userA.getIndividualSteps());
        System.out.println("Global total steps: " + StepCounter.getTotalStepsAllUsers());

        userB.walk(1200);
        System.out.println("\nUser B walks 1200 steps.");
        System.out.println("User B individual steps: " + userB.getIndividualSteps());
        System.out.println("Global total steps: " + StepCounter.getTotalStepsAllUsers());

        userA.walk(300);
        System.out.println("\nUser A walks another 300 steps.");
        System.out.println("User A individual steps: " + userA.getIndividualSteps());
        System.out.println("User B individual steps: " + userB.getIndividualSteps());
        System.out.println("Global total steps: " + StepCounter.getTotalStepsAllUsers());

        StepCounter.resetGlobalSteps();
        System.out.println("\nGlobal steps reset.");
        System.out.println("User A individual steps remain: " + userA.getIndividualSteps());
        System.out.println("User B individual steps remain: " + userB.getIndividualSteps());
        System.out.println("Global total steps: " + StepCounter.getTotalStepsAllUsers());
    }
}