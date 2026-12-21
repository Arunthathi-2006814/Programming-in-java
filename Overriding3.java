class Examination {

    void calculateResult() {
        System.out.println("General Examination Result");
    }
}


class TheoryExamination extends Examination {

    @Override
    void calculateResult() {
        int written = 80;
        int internal = 90;

        double result = (written * 0.80) + (internal * 0.20);

        System.out.println("Theory Examination Result: " + result);
    }
}


class PracticalExamination extends Examination {

    @Override
    void calculateResult() {
        int practical = 85;
        int viva = 90;

        double result = (practical * 0.60) + (viva * 0.40);

        System.out.println("Practical Examination Result: " + result);
    }
}


class ProjectExamination extends Examination {

    @Override
    void calculateResult() {
        int project = 90;
        int presentation = 80;

        double result = (project * 0.70) + (presentation * 0.30);

        System.out.println("Project Examination Result: " + result);
    }
}

public class Overriding3 {

    public static void main(String[] args) {

        
        Examination[] e = new Examination[3];

        // Storing child class objects
        e[0] = new TheoryExamination();
        e[1] = new PracticalExamination();
        e[2] = new ProjectExamination();

        for (int i = 0; i < e.length; i++) {
            e[i].calculateResult();
        }
    }
}