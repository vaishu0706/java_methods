class Demo {
	int fun() {
		int x = 10;
		System.out.println("in fun");
		return x+x;
	}

	public static void main(String[]args) {
		Demo obj = new Demo();
		int y = obj.fun();
		System.out.println(y);

	}
}
