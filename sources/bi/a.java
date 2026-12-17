package bi;

import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.keystore.aes.AesKsParamException;
import com.onesignal.inAppMessages.internal.prompt.impl.zGo.sFYok;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import la.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f3229a = new ConcurrentHashMap();

    /* JADX WARN: Unreachable blocks removed: 8, instructions: 8 */
    public static SecretKey a(String str, Boolean bool) throws AesKsParamException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            Key key = keyStore.getKey(str, null);
            if (key instanceof SecretKey) {
                return (SecretKey) key;
            }
            if (!bool.booleanValue()) {
                return null;
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
            return keyGenerator.generateKey();
        } catch (IOException e10) {
            e10.getMessage();
            throw new AesKsParamException("IOException : " + e10.getMessage());
        } catch (InvalidAlgorithmParameterException e11) {
            e11.getMessage();
            throw new AesKsParamException("InvalidAlgorithmParameterException : " + e11.getMessage());
        } catch (KeyStoreException e12) {
            e12.getMessage();
            throw new AesKsParamException("KeyStoreException : " + e12.getMessage());
        } catch (NoSuchAlgorithmException e13) {
            e13.getMessage();
            throw new AesKsParamException("NoSuchAlgorithmException : " + e13.getMessage());
        } catch (NoSuchProviderException e14) {
            e14.getMessage();
            throw new AesKsParamException("NoSuchProviderException : " + e14.getMessage());
        } catch (UnrecoverableKeyException e15) {
            e15.getMessage();
            throw new AesKsParamException("UnrecoverableKeyException : " + e15.getMessage());
        } catch (CertificateException e16) {
            e16.getMessage();
            throw new AesKsParamException("CertificateException : " + e16.getMessage());
        } catch (Exception e17) {
            e17.getMessage();
            throw new AesKsParamException("Exception : " + e17.getMessage());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 7, instructions: 7 */
    public static byte[] b(SecretKey secretKey, byte[] bArr) throws AesKsParamException {
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, secretKey, new GCMParameterSpec(128, bArrCopyOf));
            return cipher.doFinal(bArr, 12, bArr.length - 12);
        } catch (InvalidAlgorithmParameterException e10) {
            e10.getMessage();
            throw new AesKsParamException("InvalidAlgorithmParameterException : " + e10.getMessage());
        } catch (InvalidKeyException e11) {
            e11.getMessage();
            throw new AesKsParamException("InvalidKeyException : " + e11.getMessage());
        } catch (NoSuchAlgorithmException e12) {
            e12.getMessage();
            throw new AesKsParamException("NoSuchAlgorithmException : " + e12.getMessage());
        } catch (BadPaddingException e13) {
            e13.getMessage();
            throw new AesKsParamException("BadPaddingException : " + e13.getMessage());
        } catch (IllegalBlockSizeException e14) {
            e14.getMessage();
            throw new AesKsParamException("IllegalBlockSizeException : " + e14.getMessage());
        } catch (NoSuchPaddingException e15) {
            e15.getMessage();
            throw new AesKsParamException("NoSuchPaddingException : " + e15.getMessage());
        } catch (Exception e16) {
            e16.getMessage();
            throw new AesKsParamException("Exception: " + e16.getMessage());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static SecretKey c(String str, Boolean bool) throws AesKsParamException {
        if (TextUtils.isEmpty(str)) {
            throw new AesKsParamException("alias is null");
        }
        ConcurrentHashMap concurrentHashMap = f3229a;
        if (((SecretKey) concurrentHashMap.get(str)) == null) {
            synchronized (a.class) {
                try {
                    if (((SecretKey) concurrentHashMap.get(str)) == null) {
                        SecretKey secretKeyA = a(str, bool);
                        if (secretKeyA == null) {
                            throw new AesKsParamException("AES GCM is decrypt,but alias is null");
                        }
                        concurrentHashMap.put(str, secretKeyA);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return (SecretKey) concurrentHashMap.get(str);
    }

    /* JADX WARN: Unreachable blocks removed: 6, instructions: 6 */
    public static byte[] d(SecretKey secretKey, byte[] bArr) throws AesKsParamException {
        byte[] bArrCopyOf = new byte[0];
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKey);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            byte[] iv2 = cipher.getIV();
            if (iv2 != null && iv2.length == 12) {
                bArrCopyOf = Arrays.copyOf(iv2, iv2.length + bArrDoFinal.length);
                System.arraycopy(bArrDoFinal, 0, bArrCopyOf, iv2.length, bArrDoFinal.length);
            }
            return bArrCopyOf;
        } catch (InvalidKeyException e10) {
            e10.getMessage();
            throw new AesKsParamException("InvalidKeyException : " + e10.getMessage());
        } catch (NoSuchAlgorithmException e11) {
            e11.getMessage();
            throw new AesKsParamException(sFYok.ajxAQyLNcOTu + e11.getMessage());
        } catch (BadPaddingException e12) {
            e12.getMessage();
            throw new AesKsParamException("BadPaddingException : " + e12.getMessage());
        } catch (IllegalBlockSizeException e13) {
            e13.getMessage();
            throw new AesKsParamException("IllegalBlockSizeException : " + e13.getMessage());
        } catch (NoSuchPaddingException e14) {
            e14.getMessage();
            throw new AesKsParamException("NoSuchPaddingException : " + e14.getMessage());
        } catch (Exception e15) {
            e15.getMessage();
            throw new AesKsParamException("Exception : " + e15.getMessage());
        }
    }

    public static String e(String str, String str2) throws AesKsParamException {
        SecretKey secretKeyC;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            byte[] bArrB = e0.b(str2);
            byte[] bArrB2 = new byte[0];
            if (!TextUtils.isEmpty(str) && bArrB.length > 12) {
                try {
                    secretKeyC = c(str, Boolean.FALSE);
                } catch (AesKsParamException e10) {
                    e10.getMessage();
                    secretKeyC = null;
                }
                if (secretKeyC != null) {
                    byte[] bArr = new byte[0];
                    if (bArrB.length > 12) {
                        try {
                            bArrB2 = b(secretKeyC, bArrB);
                        } catch (AesKsParamException e11) {
                            e11.getMessage();
                            bArrB2 = bArr;
                        }
                    }
                    bArrB2 = bArr;
                }
            }
            return new String(bArrB2, "UTF-8");
        } catch (UnsupportedEncodingException e12) {
            e12.getMessage();
            return "";
        }
    }

    public static String f(String str, String str2) throws AesKsParamException {
        SecretKey secretKeyC;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            byte[] bytes = str2.getBytes("UTF-8");
            byte[] bArrD = new byte[0];
            if (!TextUtils.isEmpty(str) && bytes != null) {
                try {
                    secretKeyC = c(str, Boolean.TRUE);
                } catch (AesKsParamException e10) {
                    e10.getMessage();
                    secretKeyC = null;
                }
                if (secretKeyC != null) {
                    byte[] bArr = new byte[0];
                    try {
                        bArrD = d(secretKeyC, bytes);
                    } catch (AesKsParamException e11) {
                        e11.getMessage();
                        bArrD = bArr;
                    }
                }
            }
            return e0.a(bArrD);
        } catch (UnsupportedEncodingException e12) {
            e12.getMessage();
            return "";
        }
    }
}
