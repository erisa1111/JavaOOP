package ushtrime;

public class testPerson {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Person p = new Person("Fred");
        Person q = new PersonAddress("Ethel","New York");
        System.out.println(q.sameName(p));
        System.out.println(q.getName());
        System.out.println(p.sameName(p));
        System.out.println(q.sameName(q));
	}

}
