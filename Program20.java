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
	void run(int i , float f) {
		System.out.println("in run");
		System.out.println(i);
		System.out.println(f);
	}

	public static void main(String[]args) {
		Xyz obj = new Xyz();
		obj.gun();
		obj.fun(10);

		Demo obj1 = new Demo();
		obj1.run(50);
	}
}

//error - count of arguments not mathch
