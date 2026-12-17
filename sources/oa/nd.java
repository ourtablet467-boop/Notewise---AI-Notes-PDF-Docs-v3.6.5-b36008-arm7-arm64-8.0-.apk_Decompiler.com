package oa;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kv.zBv.URuwyANFoMYWXf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nd {
    public static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr.length == 0) {
            return new byte[0];
        }
        if (bArr2 == null) {
            return new byte[0];
        }
        if (bArr2.length < 16) {
            return new byte[0];
        }
        if (bArr3 == null) {
            return new byte[0];
        }
        if (bArr3.length < 16) {
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (NullPointerException e10) {
            e10.getMessage();
            return new byte[0];
        } catch (InvalidAlgorithmParameterException e11) {
            e11.getMessage();
            return new byte[0];
        } catch (InvalidKeyException e12) {
            e12.getMessage();
            return new byte[0];
        } catch (NoSuchAlgorithmException e13) {
            e13.getMessage();
            return new byte[0];
        } catch (BadPaddingException e14) {
            e14.getMessage();
            return new byte[0];
        } catch (IllegalBlockSizeException e15) {
            e15.getMessage();
            return new byte[0];
        } catch (NoSuchPaddingException e16) {
            e16.getMessage();
            return new byte[0];
        }
    }

    public static String c(String str, byte[] bArr) {
        byte[] bArrD;
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16) {
            return "";
        }
        byte[] bArrB = ci.a.b(16);
        if (TextUtils.isEmpty(str)) {
            bArrD = new byte[0];
        } else if (bArr.length < 16) {
            bArrD = new byte[0];
        } else if (bArrB.length < 16) {
            bArrD = new byte[0];
        } else {
            try {
                bArrD = d(str.getBytes("UTF-8"), bArr, bArrB);
            } catch (UnsupportedEncodingException e10) {
                e10.getMessage();
                bArrD = new byte[0];
            }
        }
        if (bArrD == null || bArrD.length == 0) {
            return "";
        }
        String strA = la.e0.a(bArrB);
        String strA2 = la.e0.a(bArrD);
        if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2)) {
            return "";
        }
        try {
            return strA2.substring(0, 6) + strA.substring(0, 6) + strA2.substring(6, 10) + strA.substring(6, 16) + strA2.substring(10, 16) + strA.substring(16) + strA2.substring(16);
        } catch (Exception e11) {
            e11.getMessage();
            return "";
        }
    }

    public static byte[] d(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return new byte[0];
        }
        if (bArr.length == 0) {
            return new byte[0];
        }
        if (bArr2 == null) {
            return new byte[0];
        }
        if (bArr2.length < 16) {
            return new byte[0];
        }
        if (bArr3.length < 16) {
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (NullPointerException e10) {
            e10.getMessage();
            return new byte[0];
        } catch (InvalidAlgorithmParameterException e11) {
            e11.getMessage();
            return new byte[0];
        } catch (InvalidKeyException e12) {
            e12.getMessage();
            return new byte[0];
        } catch (NoSuchAlgorithmException e13) {
            e13.getMessage();
            return new byte[0];
        } catch (BadPaddingException e14) {
            e14.getMessage();
            return new byte[0];
        } catch (IllegalBlockSizeException e15) {
            e15.getMessage();
            return new byte[0];
        } catch (NoSuchPaddingException e16) {
            e16.getMessage();
            return new byte[0];
        }
    }

    public static String a(String str, byte[] bArr) {
        String str2;
        String str3;
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16) {
            if (TextUtils.isEmpty(str)) {
                str2 = "";
            } else {
                try {
                    str2 = str.substring(6, 12) + str.substring(16, 26) + str.substring(32, 48);
                } catch (Exception e10) {
                    e10.getMessage();
                    str2 = "";
                }
            }
            if (TextUtils.isEmpty(str)) {
                str3 = "";
            } else {
                try {
                    str3 = str.substring(0, 6) + str.substring(12, 16) + str.substring(26, 32) + str.substring(48);
                } catch (Exception e11) {
                    e11.getMessage();
                    str3 = "";
                }
            }
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                byte[] bArrB = la.e0.b(str2);
                if (TextUtils.isEmpty(str3) || bArr.length < 16 || bArrB.length < 16) {
                    return "";
                }
                try {
                    return new String(b(la.e0.b(str3), bArr, bArrB), URuwyANFoMYWXf.YaeIxxLfjpt);
                } catch (UnsupportedEncodingException e12) {
                    e12.getMessage();
                    return "";
                }
            }
        }
        return "";
    }
}
