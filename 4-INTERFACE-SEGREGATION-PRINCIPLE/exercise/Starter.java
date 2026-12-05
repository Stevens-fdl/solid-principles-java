// ISP Practice Exercise — starter code. Contractor is forced to fake paid
// leave and health insurance. Split Employee into focused interfaces instead.
// See README.md in this folder for the full task and requirements.

interface Payable {
    double calculateSalary();
}

interface PaidLeaveEligible {
    void takePaidLeave(int days);
}

interface InsuranceEligible {
    void enrollInHealthInsurance();
}

class Contractor implements Payable {
    public double calculateSalary() {
        return 5000.0; // flat contract rate
    }
}

class FullTimeEmployee implements Payable, PaidLeaveEligible, InsuranceEligible{
    public double calculateSalary() {
        return 5000.0; // flat contract rate
    }

    public void takePaidLeave(int days) {
        System.out.println("Took " + days + " days leave.");
    }

    public void enrollInHealthInsurance() {
        System.out.println("Enrolled in health insurance.");
    }
}


public class Starter {
    public static void runPayroll(Payable worker) {
        System.out.println("Paying: " + worker.calculateSalary());
    }
    public static void main(String[] args) {
        FullTimeEmployee fullTimer = new FullTimeEmployee();
        Contractor contractor = new Contractor();

        runPayroll(contractor);
        runPayroll(fullTimer);
        fullTimer.takePaidLeave(5);
        fullTimer.enrollInHealthInsurance();

        //contractor.takePaidLeave(5);
        //contractor.enrollInHealthInsurance(); 
    }
}
