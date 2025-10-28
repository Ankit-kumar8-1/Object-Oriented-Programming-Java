class Animal {
    void sound() {
        System.out.println("I am an Animal");
    }
}

class Mammal extends Animal {
    void type() {
        System.out.println("I am a Mammal");
    }
}

interface Abilities {
    void specialAbility();
}

class Dolphin extends Mammal implements Abilities {
    public void specialAbility() {
        System.out.println("I can swim and use echolocation");
    }
}
public class Hybrid {
    public static void main(String[] args) {
        Dolphin dolphin = new Dolphin();
        dolphin.sound();
        dolphin.type();
        dolphin.specialAbility();
    }
}
