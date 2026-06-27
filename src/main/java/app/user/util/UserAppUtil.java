package app.user.util;

import java.security.SecureRandom;


public class UserAppUtil {
	private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" +
            "abcdefghijklmnopqrstuvwxyz" +
            "0123456789";
	
	public static String generateRandomPassword() {
		StringBuilder tempPass = new StringBuilder();
		for(int i=0; i<8; i++) {
			SecureRandom rand = new SecureRandom();
			int index = rand.nextInt(CHARS.length());
			tempPass.append(CHARS.charAt(index));
		}
		System.out.println(tempPass);
		return tempPass.toString();
	}
}
