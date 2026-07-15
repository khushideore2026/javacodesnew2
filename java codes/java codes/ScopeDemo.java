class ScopeDemo {

    int instanceVar = 100; // Instance Variable
    static int staticVar = 200; // Static Variable

    void display() {
        int localVar = 300; // Local Variable

        System.out.println("Name : Khushi Deore");
        System.out.println("Enrollment No : 0873CS241087");
        System.out.println("Instance Variable : " + instanceVar);
        System.out.println("Static Variable : " + staticVar);
        System.out.println("Local Variable : " + localVar);
    }

    public static void main(String args[]) {
        ScopeDemo obj = new ScopeDemo();
        obj.display();
    }
}