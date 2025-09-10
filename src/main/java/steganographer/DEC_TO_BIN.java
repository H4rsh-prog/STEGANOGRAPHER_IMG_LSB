package steganographer;

public class DEC_TO_BIN {
	public static String convert(int b8) {
		return String.format("%8s", Integer.toBinaryString(b8 & 0xFF)).replace(' ', '0');
	}
}
