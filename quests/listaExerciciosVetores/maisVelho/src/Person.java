public class Person {
    private String name;
    private int yO;

    public Person () {}
    public Person (String name, int yO) {
        this.name = name;
        this.yO = yO;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getyO() {
        return yO;
    }

    public void setyO(int yO) {
        this.yO = yO;
    }
}
