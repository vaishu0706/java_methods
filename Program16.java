class Xyz {
	void fun(int x) {
		System.out.println("in fun");
		System.out.println(x);
	}
}

class Demo {
	void run(float f) {
		System.out.println("in run");
		system.out.println(f);
	}

	public static void main(String[]args) {
		Demo obj = new Demo();
		obj.run(30.5);

		Xyz obj1 = new Xyz();
		obj1.fun(5);
	}
}

//error-incompatible type
