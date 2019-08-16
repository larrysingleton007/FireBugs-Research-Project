private static final byte[] SALT = {
        (byte) 0xde, (byte) 0x33, (byte) 0x10, (byte) 0x12,
        (byte) 0xde, (byte) 0x33, (byte) 0x10, (byte) 0x12,
};

private static final String SALT2 = "SomeConstantString";

public static String encrypt(String plain)
{
 if(plain == null || plain.equals(""))
 	return "";

 try {
  SecretKeyFactory keyFactory = 
	SecretKeyFactory.getInstance("PBEWithMD5AndDES");
  SecretKey key = 
	keyFactory.generateSecret(new PBEKeySpec(SALT2.toCharArray()));
  Cipher pbeCipher = Cipher.getInstance("PBEWithMD5AndDES");
  pbeCipher.init(Cipher.ENCRYPT_MODE, key, new PBEParameterSpec(SALT, 20));
  return base64Encode(pbeCipher.doFinal(plain.getBytes("UTF-8")));
 }
}

