package ai;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import la.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f394a = {"SHA-256", "SHA-384", "SHA-512"};

    public static byte[] a(char[] cArr, byte[] bArr, int i11, boolean z5) {
        try {
            return (z5 ? SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256") : SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1")).generateSecret(new PBEKeySpec(cArr, bArr, 10000, i11)).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
            e10.getMessage();
            return new byte[0];
        }
    }

    public static String b(String str) {
        byte[] bytes;
        byte[] bArrDigest;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty("SHA-256")) {
            for (int i11 = 0; i11 < 3; i11++) {
                String[] strArr = f394a;
                if (strArr[i11].equals("SHA-256")) {
                    try {
                        bytes = str.getBytes("UTF-8");
                    } catch (UnsupportedEncodingException unused) {
                        bytes = new byte[0];
                    }
                    if (bytes == null || TextUtils.isEmpty("SHA-256")) {
                        bArrDigest = new byte[0];
                    } else {
                        int i12 = 0;
                        while (true) {
                            if (i12 >= 3) {
                                bArrDigest = new byte[0];
                                break;
                            }
                            if (strArr[i12].equals("SHA-256")) {
                                try {
                                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                    messageDigest.update(bytes);
                                    bArrDigest = messageDigest.digest();
                                    break;
                                } catch (NoSuchAlgorithmException unused2) {
                                    bArrDigest = new byte[0];
                                    break;
                                }
                            }
                            i12++;
                        }
                    }
                    return e0.a(bArrDigest);
                }
            }
        }
        return "";
    }
}
