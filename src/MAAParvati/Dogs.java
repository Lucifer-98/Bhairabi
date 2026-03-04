package MAAParvati;

class Animal {
	void love() {
		System.out.println("prabhu rakya kara");
	}
}

public class Dogs extends Animal {
	public static void main(String[] args) {
		Dogs d = new Dogs();
		d.love();
	}

}
