class Demo {
	float fun() {
		System.out.println("In fun");
		return 45;
	}

	public static void main(String[]args) {
		Demo obj = new Demo();
		System.out.println(obj.fun());
	}
}
