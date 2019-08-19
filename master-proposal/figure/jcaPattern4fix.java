public static String encrypt(String plain)
{
  if(plain == null || plain.equals(""))
        return "";

  try {
    byte[] salt = new byte[8];
    SecureRandom random = new SecureRandom();
    random.nextBytes(salt);
            
    SecretKeyFactory keyFactory = 
	    SecretKeyFactory.getInstance("PBEWithMD5AndDES");
    SecretKey key = 
	    keyFactory.generateSecret(new PBEKeySpec(SALT2.toCharArray()));
    Cipher pbeCipher = Cipher.getInstance("PBEWithMD5AndDES");
    pbeCipher.init(Cipher.ENCRYPT_MODE, key, 
		    new PBEParameterSpec(salt, pow(10,7)));
    return base64Encode(pbeCipher.doFinal(plain.getBytes("UTF-8")));
  }
}
