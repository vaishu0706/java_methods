class Xyz {
	void fun() {
		System.out.println("in fun");
	}
}

class Demo {
	void run() {
		System.out.println("in run");
	}

	public static void main(String[]args) {
		run();
		Xyz.fun();
	}
}
