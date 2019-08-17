SecretKeySpec secretKeySpec = null;
try {
    SecureRandom secureRandom = SecureRandom.getInstance("SHA1PRNG");
    secureRandom.setSeed(secureRandom.generateSeed(55));
    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
    keyGenerator.init(128, secureRandom);
    secretKeySpec = 
	    new SecretKeySpec((keyGenerator.generateKey()).getEncoded(), "AES");
}
