public class Person {
    private String name;
    private int yearsOld;
    private double height;

    public Person () {}

    public Person(String name, int yearsOld, double height) {
        this.name = name;
        this.yearsOld = yearsOld;
        this.height = height;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public int getYearsOld() {
        return yearsOld;
    }

    public void setYearsOld(int yearsOld) {
        this.yearsOld = yearsOld;
    }
}
