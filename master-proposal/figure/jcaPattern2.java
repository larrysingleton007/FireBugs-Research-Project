@NonNull
public static String md5(final String text) {
	try {
		final MessageDigest digest = MessageDigest.getInstance("MD5");
		digest.update(text.getBytes(CharEncoding.UTF_8), 0, text.length());
		return new BigInteger(1, digest.digest()).toString(16);
	} catch (NoSuchAlgorithmException | UnsupportedEncodingException e) {
		Log.e("CryptUtils.md5", e);
	}
	return StringUtils.EMPTY;
}
