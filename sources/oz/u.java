package oz;

import android.content.Context;
import android.text.TextUtils;
import android.util.Patterns;
import com.huawei.hms.network.ai.a0;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.util.Date;
import java.util.Locale;
import org.msgpack.core.MessagePack;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h2 f33742a = h2.v("jpg", "jpeg", "png", "gif", "bmp", "webp", "svg", "tif", "tiff", "heic", "heif", ao.n.COLLECTION_NAME, "txt", "doc", "docx", "ppt", "pptx", "xls", "xlsx", "zip", "rar", "7z");

    public static String a(String str) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    public static String b(double d11) {
        return c(d11) + " GB";
    }

    public static String c(double d11) {
        double dRound = Math.round(d11 * 10.0d) / 10.0d;
        return dRound == Math.floor(dRound) ? String.valueOf((int) dRound) : String.valueOf(dRound);
    }

    public static String d(String str) {
        String strTrim;
        if (str != null) {
            int length = str.length();
            int iCharCount = 0;
            while (true) {
                if (iCharCount >= length) {
                    break;
                }
                int iCodePointAt = str.codePointAt(iCharCount);
                if (Character.isWhitespace(iCodePointAt)) {
                    iCharCount += Character.charCount(iCodePointAt);
                } else {
                    strTrim = str.trim();
                    int iLastIndexOf = strTrim.lastIndexOf(46);
                    if (iLastIndexOf > 0 && iLastIndexOf != strTrim.length() - 1) {
                        if (f33742a.contains(strTrim.substring(iLastIndexOf + 1).toLowerCase(Locale.ROOT))) {
                            strTrim = strTrim.substring(0, iLastIndexOf);
                        }
                    }
                }
            }
            strTrim = "";
        } else {
            strTrim = "";
        }
        return strTrim.substring(0, Math.min(strTrim.length(), 100)).trim();
    }

    public static String e(long j11) {
        long j12 = j11 / 1000;
        return String.format(Locale.getDefault(), "%02d:%02d", Long.valueOf(j12 / 60), Long.valueOf(j12 % 60));
    }

    public static String f(double d11) {
        DecimalFormat decimalFormat = new DecimalFormat("#.#");
        if (d11 >= 1000.0d && d11 <= 999999.0d) {
            String str = decimalFormat.format(d11 / 1000.0d) + "K";
            return str.endsWith(".0") ? str.replace(".0", "") : str;
        }
        if (d11 <= 999999.0d) {
            return String.format(Locale.getDefault(), "%.0f", Double.valueOf(d11));
        }
        String str2 = decimalFormat.format(d11 / 1000000.0d) + "M";
        return str2.endsWith(".0") ? str2.replace(".0", "") : str2;
    }

    public static String g(Context context, long j11) {
        DateFormat mediumDateFormat = android.text.format.DateFormat.getMediumDateFormat(context);
        DateFormat timeFormat = android.text.format.DateFormat.getTimeFormat(context);
        Date date = new Date(j11);
        return mediumDateFormat.format(date) + ", " + timeFormat.format(date);
    }

    public static String h(double d11) {
        return String.format(Locale.getDefault(), "%.2f", Double.valueOf(Math.max(0.009999999776482582d, d11)));
    }

    public static boolean i(String str) {
        if (str.matches("^[a-zA-Z0-9 ]*$")) {
            int length = str.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!Character.isWhitespace(iCodePointAt)) {
                    return true;
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
        return false;
    }

    public static boolean j(String str) {
        String strTrim = str.trim();
        int length = strTrim.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = strTrim.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                if (strTrim.length() > 100 || strTrim.length() < 1) {
                    break;
                }
                return true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return false;
    }

    public static boolean k(String str) {
        String strTrim = str.trim();
        int length = strTrim.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = strTrim.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                if (strTrim.length() > 100 || strTrim.length() < 3 || !i(strTrim)) {
                    break;
                }
                return true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return false;
    }

    public static boolean l(String str) {
        return !TextUtils.isEmpty(str) && Patterns.EMAIL_ADDRESS.matcher(str).matches();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[RETURN] */
    public static boolean m(String str) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                try {
                    if (!str.matches("\\d+$")) {
                        String[] strArrSplit = str.split(a0.f11194n);
                        if (strArrSplit.length != 2) {
                            break;
                        }
                        int i11 = Integer.parseInt(strArrSplit[0].trim());
                        int i12 = Integer.parseInt(strArrSplit[1].trim());
                        if (i11 <= 0 || i12 < i11) {
                            break;
                        }
                        return true;
                    }
                    if (Integer.parseInt(str.trim()) > 0) {
                        return true;
                    }
                } catch (NumberFormatException unused) {
                    break;
                }
            } else {
                iCharCount += Character.charCount(iCodePointAt);
            }
        }
        return false;
    }

    public static boolean n(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^\\S{8,20}$");
    }

    public static String o(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                String hexString = Integer.toHexString(b11 & MessagePack.Code.EXT_TIMESTAMP);
                if (hexString.length() == 1) {
                    sb2.append('0');
                }
                sb2.append(hexString);
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException("Error computing SHA-256 hash", e10);
        }
    }
}
