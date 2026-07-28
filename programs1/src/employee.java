class employee{

public void m1(int a){
    System.out.println("m1 method with int parameter");
}

public void m1(double a){

    System.out.println("m1 method with int parameter");
}

public static void main(String args[]){
    employee e = new employee();
    e.m1(33.55d);

}

public static void main(String args){

    System.out.println("main method without array string");
}
}