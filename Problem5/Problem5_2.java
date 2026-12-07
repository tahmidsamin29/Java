package Problem5;

class PetDog{
    String name;
    int age;
    String breed;

    PetDog(){
        name = "Unknown";
        age = 0;
        breed = "Unknown";
    }
    PetDog(String name, int age, String breed){
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    void Bark(){
        System.out.println(name + " barked!");
    }
    void Spin(){
        System.out.println(name + " spun!");
    }
    void Run(){
        System.out.println(name + " ran!");
    }
}

public class Problem5_2 {
    public static void main(String[] args) {
    PetDog d1 = new PetDog("Dog" , 2, "Husky");
        d1.Bark();
        d1.Spin();
        d1.Run();
    }
}
