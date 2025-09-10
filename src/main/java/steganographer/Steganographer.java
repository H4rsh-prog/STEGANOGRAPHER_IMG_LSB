package steganographer;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Steganographer {
	public static boolean graph(File f_in, String msg, File f_out) throws IOException {
		BufferedImage inpBuffer = ImageIO.read(f_in);
		int X = inpBuffer.getWidth();
		int Y = inpBuffer.getHeight();
		int itr_byte = 0;
		int itr_str = 0;
		int str_indx = 0;
		int str_len = msg.length();
		byte[] byte_str = msg.getBytes();
		String bin_str = DEC_TO_BIN.convert(byte_str[0]);
		for(int y=0;y<Y;y++) {
			if(itr_str>=str_len) {break;}
			for(int x=0;x<X;x++) {
				if(itr_str>=str_len) {break;}
				Color inpCOL = new Color(inpBuffer.getRGB(x, y));
				Color outCOL;
				if(itr_byte == 2) {
					itr_byte = 0;
					str_indx = 0;
					itr_str++;
					outCOL = new Color(	BINSTR_TO_DEC.convert(changeBinary(DEC_TO_BIN.convert(inpCOL.getRed()), bin_str.charAt(6))),
										BINSTR_TO_DEC.convert(changeBinary(DEC_TO_BIN.convert(inpCOL.getGreen()), bin_str.charAt(7))),
										inpCOL.getBlue(),
										inpCOL.getAlpha()
										);
					if(itr_str!=str_len) {bin_str = DEC_TO_BIN.convert(byte_str[itr_str]);}
				} else {
					itr_byte++;
					outCOL = new Color(	BINSTR_TO_DEC.convert(changeBinary(DEC_TO_BIN.convert(inpCOL.getRed()), bin_str.charAt(str_indx))),
										BINSTR_TO_DEC.convert(changeBinary(DEC_TO_BIN.convert(inpCOL.getGreen()), bin_str.charAt(str_indx+1))),
										BINSTR_TO_DEC.convert(changeBinary(DEC_TO_BIN.convert(inpCOL.getBlue()), bin_str.charAt(str_indx+2))),
										inpCOL.getAlpha()
										);
					str_indx = 3;
				}
				inpBuffer.setRGB(x, y, outCOL.getRGB());
			}
		}
		return ImageIO.write(inpBuffer, "png", f_out);
	}
	private static String changeBinary(String BYTE, char bin) {
		char[] bin_arr =  BYTE.toCharArray();
		bin_arr[7] = bin;
		return new String(bin_arr);
	}
	public static String readImg(File f, int approx) throws IOException {
		BufferedImage imgBuffer = ImageIO.read(f);
		int X = imgBuffer.getWidth();
		int Y = imgBuffer.getHeight();
		int itr_byte = 0;
		int indx = 0;
		String result = "";
		String str_byte = "";
		for(int y=0;y<Y;y++) {
			for(int x=0;x<X;x++){
				if(result.length()>=approx) {return result;}
//				System.out.println(((float)y/Y)*100 + " len :: "+str_byte);
				Color COL = new Color(imgBuffer.getRGB(x, y));
				if(itr_byte==2) {
					itr_byte = 0;
					str_byte += DEC_TO_BIN.convert(COL.getRed()).toCharArray()[7];
					str_byte += DEC_TO_BIN.convert(COL.getGreen()).toCharArray()[7];
					result += (char) BINSTR_TO_DEC.convert(str_byte);
					str_byte = "";
				} else {
					str_byte += DEC_TO_BIN.convert(COL.getRed()).toCharArray()[7];
					str_byte += DEC_TO_BIN.convert(COL.getGreen()).toCharArray()[7];
					str_byte += DEC_TO_BIN.convert(COL.getBlue()).toCharArray()[7];
					itr_byte++;
				}
				indx++;
			}
		}
		return result;
	}
}

class main_{
	public static void main(String gg[]) {
		try {
			Steganographer.graph(new File("src/main/resources/asset/img.jpg"), "This Message is Encrypted By Harsh Shrivastava", new File("src/main/resources/asset/out.png"));
			System.out.println(Steganographer.readImg(new File("src/main/resources/asset/out.png"), 50));
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("execution finished");
	}
}