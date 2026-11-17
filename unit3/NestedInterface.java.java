class A {
    interface B {
        void display();
    }
}

class C implements A.B {
    public void display() {
        System.out.println("Nested Interface Example");
    }
}

class Main {
    public static void main(String args[]) {
        C obj = new C();
        obj.display();
    }
}