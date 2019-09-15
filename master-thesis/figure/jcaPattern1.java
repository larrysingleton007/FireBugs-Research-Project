private final static byte[] KEY = "SecretKey".getBytes();
private byte[] decryptKey(final byte[] input) throws Exception {
  final Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
  cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(KEY, "AES"));
  return cipher.doFinal(input);
}
