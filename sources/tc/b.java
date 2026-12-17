package tc;

import c9.tz.ShkgrRFrwilc;
import com.google.common.base.VerifyException;
import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static String a(int i11, int i12, String str) {
        if (i11 < 0) {
            return u("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return u("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException(n2.q.g(i12, "negative size: "));
    }

    public static void b(int i11, String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(u(str, Integer.valueOf(i11)));
        }
    }

    public static void c(long j11, String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(u(str, Long.valueOf(j11)));
        }
    }

    public static void d(Object obj, String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(u(str, obj));
        }
    }

    public static void e(boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException();
        }
    }

    public static void f(boolean z5, Object obj) {
        if (!z5) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void g(boolean z5, String str, Serializable serializable, Serializable serializable2) {
        if (!z5) {
            throw new IllegalArgumentException(u(str, serializable, serializable2));
        }
    }

    public static void i(Object obj) {
        obj.getClass();
    }

    public static void j(Object obj, Object obj2, String str) {
        if (obj == null) {
            throw new NullPointerException(u(str, obj2));
        }
    }

    public static void k(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    public static void l(int i11, int i12) {
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(a(i11, i12, "index"));
        }
    }

    public static void m(int i11, int i12, int i13) {
        String strA;
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            if (i11 < 0 || i11 > i13) {
                strA = a(i11, i13, "start index");
            } else {
                strA = (i12 < 0 || i12 > i13) ? a(i12, i13, "end index") : u("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strA);
        }
    }

    public static void n(int i11, String str, boolean z5) {
        if (!z5) {
            throw new IllegalStateException(u(str, Integer.valueOf(i11)));
        }
    }

    public static void o(Object obj, String str, boolean z5) {
        if (!z5) {
            throw new IllegalStateException(u(str, obj));
        }
    }

    public static void p(String str, boolean z5) {
        if (!z5) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static void q(boolean z5) {
        if (!z5) {
            throw new IllegalStateException();
        }
    }

    public static boolean r(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean s(String str, CharSequence charSequence) {
        char c8;
        int length = charSequence.length();
        if (charSequence == str) {
            return true;
        }
        if (length == str.length()) {
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = charSequence.charAt(i11);
                char cCharAt2 = str.charAt(i11);
                if (cCharAt == cCharAt2 || ((c8 = (char) ((cCharAt | ' ') - 97)) < 26 && c8 == ((char) ((cCharAt2 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean t(char c8) {
        return c8 >= 'A' && c8 <= 'Z';
    }

    public static String u(String str, Object... objArr) {
        int iIndexOf;
        String string;
        String strValueOf = String.valueOf(str);
        int i11 = 0;
        for (int i12 = 0; i12 < objArr.length; i12++) {
            Object obj = objArr[i12];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e10) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e10);
                    StringBuilder sbO = df.f.o("<", str2, " threw ");
                    sbO.append(e10.getClass().getName());
                    sbO.append(">");
                    string = sbO.toString();
                }
            }
            objArr[i12] = string;
        }
        StringBuilder sb2 = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i13 = 0;
        while (i11 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i13)) != -1) {
            sb2.append((CharSequence) strValueOf, i13, iIndexOf);
            sb2.append(objArr[i11]);
            i13 = iIndexOf + 2;
            i11++;
        }
        sb2.append((CharSequence) strValueOf, i13, strValueOf.length());
        if (i11 < objArr.length) {
            sb2.append(" [");
            sb2.append(objArr[i11]);
            for (int i14 = i11 + 1; i14 < objArr.length; i14++) {
                sb2.append(", ");
                sb2.append(objArr[i14]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static b0 v(b0 b0Var) {
        if ((b0Var instanceof d0) || (b0Var instanceof c0)) {
            return b0Var;
        }
        return b0Var instanceof Serializable ? new c0(b0Var) : new d0(b0Var);
    }

    public static String w(String str) {
        int length = str.length();
        int i11 = 0;
        while (i11 < length) {
            if (t(str.charAt(i11))) {
                char[] charArray = str.toCharArray();
                while (i11 < length) {
                    char c8 = charArray[i11];
                    if (t(c8)) {
                        charArray[i11] = (char) (c8 ^ ' ');
                    }
                    i11++;
                }
                return String.valueOf(charArray);
            }
            i11++;
        }
        return str;
    }

    public static ae.s x(Object obj) {
        return new ae.s(obj.getClass().getSimpleName());
    }

    public static String y(String str) {
        int length = str.length();
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i11 < length) {
                    char c8 = charArray[i11];
                    if (c8 >= 'a' && c8 <= 'z') {
                        charArray[i11] = (char) (c8 ^ ' ');
                    }
                    i11++;
                }
                return String.valueOf(charArray);
            }
            i11++;
        }
        return str;
    }

    public static void z(Object obj, String str, boolean z5) {
        if (!z5) {
            throw new VerifyException(u(str, obj));
        }
    }

    public static void h(int i11, int i12) {
        String strU;
        if (i11 < 0 || i11 >= i12) {
            if (i11 < 0) {
                strU = u("%s (%s) must not be negative", "index", Integer.valueOf(i11));
            } else {
                if (i12 < 0) {
                    throw new IllegalArgumentException(n2.q.g(i12, ShkgrRFrwilc.tfSqxwSGqRBsJ));
                }
                strU = u("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
            }
            throw new IndexOutOfBoundsException(strU);
        }
    }
}
