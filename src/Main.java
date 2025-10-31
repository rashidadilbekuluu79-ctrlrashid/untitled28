public class Main {
    public static void main (String[] args){

        Animal shark = new Shark();
        Animal turtle = new Turtle();
        Animal eagle = new Eagle();

        Animal[] animals = {shark,turtle,eagle};

        Shark[] sharks = new Shark [animals.length];
        Turtle[] turtles = new Turtle[animals.length];
        Eagle[] eagles = new Eagle[animals.length];

        int sharkIndex = 0;
        int turtleIndex = 0;
        int eagleIndex = 0;

        for (Animal a : animals) {
            if (a instanceof Shark) {
                System.out.println("Найден Shark, класс: " + a.getClass().getSimpleName());
                ((Shark) a).attack();
                sharks[sharkIndex++] = (Shark) a;
            } else if (a instanceof Turtle) {
                System.out.println("Найден Turtle, класс: " + a.getClass().getSimpleName());
                ((Turtle) a).swim();
                turtles[turtleIndex++] = (Turtle) a;
            } else if (a instanceof Eagle) {
                System.out.println("Найден Eagle, класс: " + a.getClass().getSimpleName());
                ((Eagle) a).fly();
                eagles[eagleIndex++] = (Eagle) a;

            }
        }
    }
}