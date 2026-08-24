void main() {
    List<String> list = new ArrayList<>();

    list.add("Maria");
    list.add("Alex");
    list.add("Ronaldo");
    list.add("Ana");
    list.add(2, "Marcos");

    System.out.println(list.size());

    list.remove("Ana");
    list.remove(1);
    list.removeIf(x -> x.charAt(0) == 'M');
    for (String x : list) {
        System.out.println(x);
    }

    System.out.println("Index of Ronaldo: " + list.indexOf("Ronaldo"));
    System.out.println("Index of Ana: " + list.indexOf("Ana"));

    List<String> result = list.stream().filter(x -> x.charAt(0) == 'A').toList();
    for (String x : result) {
        System.out.println(x);
    }

    String name = list.stream().filter(x -> x.charAt(0) == 'R').findFirst().orElse(null);
    System.out.println(name);
}