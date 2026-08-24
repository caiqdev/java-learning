public class Student {
    String name;
    double n1, n2, n3;

    public double FinalNote() {
        return n1 + n2 + n3;
    }

    public double MissingPoints() {
        if (FinalNote() > 60)
            return 0.0;
        else {
            return 60 - FinalNote();
        }
    }
}
