class Xyz {
	void gun() {
		System.out.println("in gun");
	}
	void fun(int i) {
		System.out.println("in fun");
		System.out.println(i);
	}

}

class Demo {
	static void run(int i,float f) {
		System.out.println("in run");
		System.out.println(i);
		System.out.println(f);
	}

	public static void main(String[]args) {
		Xyz obj = new Xyz();
		obj.gun();
		obj.fun(10);

		run(10,10.7f)	;
	}
}
