package recursivealgorithms;

public class RecusiveReporting {
	public static void main(String[] args) {
		System.out.println("repeat job");
		System.out.println("repeat job");
		System.out.println("repeat job");
		System.out.println("repeat job");
		System.out.println("repeat job");
		
		for (int i = 0; i < 4; i++) {
			System.out.println("repeat job" + i);
		}
		
		repeatJob(1);
		
	}
	private static void repeatJob(int i) {
		System.out.println("repeat job " + i);
	}
	

}
