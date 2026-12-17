package na;

import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class md {
    public static String a(String str, double d11) {
        if (str != null) {
            int length = str.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!Character.isWhitespace(iCodePointAt)) {
                    try {
                        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(Locale.getDefault());
                        currencyInstance.setCurrency(Currency.getInstance(str.toUpperCase(Locale.ROOT)));
                        return currencyInstance.format(d11);
                    } catch (IllegalArgumentException unused) {
                        return null;
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
        return null;
    }

    public static String b(String str, String str2, double d11, double d12) {
        int iIndexOf;
        if (str != null) {
            int length = str.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!Character.isWhitespace(iCodePointAt)) {
                    String strA = a(str2, d11);
                    String strA2 = a(str2, d12);
                    if (strA != null && strA2 != null) {
                        String strC = c(strA);
                        String strC2 = c(strA2);
                        if (strC != null && strC2 != null && (iIndexOf = str.indexOf(strC)) >= 0) {
                            return str.substring(0, iIndexOf) + strC2 + str.substring(strC.length() + iIndexOf);
                        }
                    }
                    return strA2;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
        return a(str2, d12);
    }

    public static String c(String str) {
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < str.length(); i13++) {
            if (Character.isDigit(str.charAt(i13))) {
                if (i11 < 0) {
                    i11 = i13;
                }
                i12 = i13;
            }
        }
        if (i11 < 0 || i12 < 0) {
            return null;
        }
        return str.substring(i11, i12 + 1);
    }
}
