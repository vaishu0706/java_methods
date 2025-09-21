class Xyz {
	void fun() {
		System.out.println("n fun");
	}
}

class Demo {
	void run() {
		System.out.println("in run");
	}

	public static void main(String[]args) {
		Demo obj = new Demo();
		obj.run();

		Xyz obj1 = new Xyz();
		obj1.fun();
	}
}
