class Xyz {
	static void fun() {
		System.out.println("In fun");
	}
}

class demo {
	static void run() {
		System.out.println("in run");
	}

	public static void main(String[]args) {
		run();
		Xyz.fun();
	}
}
