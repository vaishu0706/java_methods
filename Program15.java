class Xyz {
	void fun(int x) {
		System.out.println("in fun");
	}
}

class Demo {
	void run(float f) {
		System.out.println("in run");
	}

	public static void main(String[]args) {
		Demo obj = new Demo();
		obj.run();

		Xyz obj1 = new Xyz();
		obj1.fun();
	}
}

// parameter missing
