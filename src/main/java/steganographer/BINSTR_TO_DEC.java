package steganographer;

public class BINSTR_TO_DEC {
	public final static int[] binaryIntForm = {128,64,32,16,8,4,2,1};
	public static int convert(String bin_str) {
		int dec = 0;
		int indx = 0;
		for(char bin : bin_str.toCharArray()) {
			if(bin=='1') {
				dec += binaryIntForm[indx];
			}
			indx++;
		}
		return dec;
	}
}
