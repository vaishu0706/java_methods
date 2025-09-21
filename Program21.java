class Xyz {
	void gun() {
		System.out.println("in gun");
	}
	void fun(int x) {
		System.out.println("in fun");
		System.out.println(x);
	}
}

class Demo {
	void run(int i,float f) {
		System.out.println("in gun");
		System.out.println(i);
		System.out.println(f);
	}

	public static void main(String[]args) {
		Xyz obj = new Xyz();
		obj.gun();
		obj.gun(10);

		Demo obj2 = new Demo();
		obj2.run(34.5f,20);
	}
}
