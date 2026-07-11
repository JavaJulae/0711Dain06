class Animal {
    //멤버변수 & 객체변수
    String name = "동물";
    int age = 2;
    double weight = 5.0;
    double height = 40.0;

    //멤버함수 & 메소드
    void run(){
        System.out.println(this.name);
        System.out.println("RUN");
    }
    void eat(){
        System.out.println(this.name);
        System.out.println("EAT");
    }
    void sleep(){
        System.out.println(this.name);
        System.out.println("SLEEP");
    }
    void playWith(Animal an){
        System.out.print(this.name);
        System.out.print(an.name);
        System.out.println("둘이서 잘 놀고 있네요~~");
    }

}

public class Main {
    public static void main(String[] args) {
        Animal cat = new Animal();
        cat.name = "감자";
        Animal dog = new Animal();
        dog.name = "DOG";
        Animal lion = new Animal();
        lion.name = "LION";

        System.out.printf("%d, %f, %s", cat.age, cat.weight, cat.name);

        cat.run();
        dog.run();
        lion.run();
    }
}

