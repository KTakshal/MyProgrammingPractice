package STRING__PROGRAMMING;

public class P20_uniquechar {

	public static void main(String[] args) {
		String str="falafal";
		String uni ="";
		
		boolean [] b = new boolean[str.length()];
		
		for (int i = 0; i < b.length; i++) {
			if (b[i] == false ) {
				int count =1;
				for (int j = i+1; j < b.length; j++) {
					if (str.charAt(i) == str.charAt(j)) {
						count++;
						b[j]= true;
					}
				}
				if (count ==1) {
					uni = uni + str.charAt(i);
					break;
				}
			}
		}
		if (uni.isEmpty()) {
			System.out.println((-1));
		}
		else {
			char c = uni.charAt(0);
			System.out.println(str.indexOf(c) + 1);
		}
	}

}
