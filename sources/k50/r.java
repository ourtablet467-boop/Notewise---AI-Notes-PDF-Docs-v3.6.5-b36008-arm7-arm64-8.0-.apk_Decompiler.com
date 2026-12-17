package k50;

import gt.ZllD.AZrwAcPg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import na.fe;
import na.ge;
import na.t0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r extends p {
    public static String A(String str, String prefix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (!K(str, prefix)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String B(String str, String suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        if (!k(str, suffix)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String C(String str, char c8, char c11) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strReplace = str.replace(c8, c11);
        Intrinsics.checkNotNullExpressionValue(strReplace, "replace(...)");
        return strReplace;
    }

    public static String D(String str, String oldValue, String newValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        int iN = n(str, oldValue, 0, false);
        if (iN < 0) {
            return str;
        }
        int length = oldValue.length();
        int i11 = length >= 1 ? length : 1;
        int length2 = newValue.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        int i12 = 0;
        do {
            sb2.append((CharSequence) str, i12, iN);
            sb2.append(newValue);
            i12 = iN + length;
            if (iN >= str.length()) {
                break;
            }
            iN = n(str, oldValue, iN + i11, false);
        } while (iN > 0);
        sb2.append((CharSequence) str, i12, str.length());
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final void E(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(n2.q.g(i11, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List F(int i11, CharSequence charSequence, String str) {
        E(i11);
        int iN = n(charSequence, str, 0, false);
        if (iN == -1 || i11 == 1) {
            return ge.c(charSequence.toString());
        }
        boolean z5 = i11 > 0;
        int i12 = 10;
        if (z5 && i11 <= 10) {
            i12 = i11;
        }
        ArrayList arrayList = new ArrayList(i12);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iN).toString());
            length = str.length() + iN;
            if (z5 && arrayList.size() == i11 - 1) {
                break;
            }
            iN = n(charSequence, str, length, false);
        } while (iN != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List G(CharSequence charSequence, String[] delimiters, int i11) {
        int i12 = (i11 & 4) != 0 ? 0 : 2;
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return F(i12, charSequence, str);
            }
        }
        E(i12);
        c cVar = new c(charSequence, i12, new q(fe.a(delimiters), 1));
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        c60.j jVar = new c60.j(cVar, 1);
        ArrayList arrayList = new ArrayList(p40.m.e(jVar, 10));
        Iterator it = jVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            h50.f range = (h50.f) bVar.next();
            Intrinsics.checkNotNullParameter(charSequence, "<this>");
            Intrinsics.checkNotNullParameter(range, "range");
            arrayList.add(charSequence.subSequence(range.f22034b, range.f22035c + 1).toString());
        }
    }

    public static List H(String str, char[] delimiters) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return F(0, str, String.valueOf(delimiters[0]));
        }
        E(0);
        c cVar = new c(str, 0, new q(delimiters, 0));
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        c60.j jVar = new c60.j(cVar, 1);
        ArrayList arrayList = new ArrayList(p40.m.e(jVar, 10));
        Iterator it = jVar.iterator();
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return arrayList;
            }
            h50.f range = (h50.f) bVar.next();
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(range, "range");
            arrayList.add(str.subSequence(range.f22034b, range.f22035c + 1).toString());
        }
    }

    public static boolean I(String str, int i11, String prefix, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return !z5 ? str.startsWith(prefix, i11) : y(i11, 0, prefix.length(), str, prefix, z5);
    }

    public static boolean J(String str, String prefix, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return !z5 ? str.startsWith(prefix) : y(0, 0, prefix.length(), str, prefix, z5);
    }

    public static boolean K(String str, String prefix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return J(str, prefix, false);
    }

    public static String L(char c8, String str, String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iP = p(c8, 0, 6, str);
        if (iP == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iP + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String M(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iQ = q(str, delimiter, 0, false, 6);
        if (iQ == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(delimiter.length() + iQ, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String N(char c8, String str, String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iU = u(str, 0, 6, c8);
        if (iU == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iU + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String O(String missingDelimiterValue, String delimiter) {
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iQ = q(missingDelimiterValue, delimiter, 0, false, 6);
        if (iQ == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iQ);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static Integer P(String str) {
        boolean z5;
        int i11;
        int i12;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        t0.a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i13 = 0;
        char cCharAt = str.charAt(0);
        int i14 = -2147483647;
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z5 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i14 = IntCompanionObject.MIN_VALUE;
                z5 = true;
            }
        } else {
            z5 = false;
            i11 = 0;
        }
        int i15 = -59652323;
        while (i11 < length) {
            int iDigit = Character.digit((int) str.charAt(i11), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i13 < i15 && (i15 != -59652323 || i13 < (i15 = i14 / 10))) || (i12 = i13 * 10) < i14 + iDigit) {
                return null;
            }
            i13 = i12 - iDigit;
            i11++;
        }
        return z5 ? Integer.valueOf(i13) : Integer.valueOf(-i13);
    }

    public static Long Q(String str) {
        boolean z5;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        t0.a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        long j11 = -9223372036854775807L;
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            z5 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z5 = false;
                i11 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j11 = Long.MIN_VALUE;
                i11 = 1;
            }
        } else {
            z5 = false;
        }
        long j12 = 0;
        long j13 = -256204778801521550L;
        while (i11 < length) {
            int iDigit = Character.digit((int) str.charAt(i11), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j12 < j13) {
                if (j13 != -256204778801521550L) {
                    return null;
                }
                j13 = j11 / ((long) 10);
                if (j12 < j13) {
                    return null;
                }
            }
            long j14 = j12 * ((long) 10);
            long j15 = iDigit;
            if (j14 < j11 + j15) {
                return null;
            }
            j12 = j14 - j15;
            i11++;
        }
        return z5 ? Long.valueOf(j12) : Long.valueOf(-j12);
    }

    public static CharSequence R(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length() - 1;
        int i11 = 0;
        boolean z5 = false;
        while (i11 <= length) {
            boolean zC = t0.c(str.charAt(!z5 ? i11 : length));
            if (z5) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i11++;
            } else {
                z5 = true;
            }
        }
        return str.subSequence(i11, length + 1);
    }

    public static boolean f(CharSequence charSequence, CharSequence other, boolean z5) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof String) {
            if (q(charSequence, (String) other, 0, z5, 2) >= 0) {
                return true;
            }
        } else if (o(charSequence, other, 0, charSequence.length(), z5, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean g(CharSequence charSequence, char c8) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return p(c8, 0, 2, charSequence) >= 0;
    }

    public static String h(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new String(bArr, a.f25818a);
    }

    public static boolean i(String str, String suffix, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return !z5 ? str.endsWith(suffix) : y(str.length() - suffix.length(), 0, suffix.length(), str, suffix, true);
    }

    public static boolean j(String str, char c8) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return str.length() > 0 && t0.b(str.charAt(m(str)), c8, false);
    }

    public static boolean k(String str, String suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return str != null ? i(str, suffix, false) : z(str, str.length() - suffix.length(), suffix, 0, suffix.length(), false);
    }

    public static boolean l(String str, String str2, boolean z5) {
        if (str == null) {
            return str2 == null;
        }
        return !z5 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static int m(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int n(CharSequence charSequence, String string, int i11, boolean z5) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        return (z5 || !(charSequence instanceof String)) ? o(charSequence, string, i11, charSequence.length(), z5, false) : ((String) charSequence).indexOf(string, i11);
    }

    public static final int o(CharSequence charSequence, CharSequence charSequence2, int i11, int i12, boolean z5, boolean z11) {
        h50.d dVar;
        if (z11) {
            int iM = m(charSequence);
            if (i11 > iM) {
                i11 = iM;
            }
            if (i12 < 0) {
                i12 = 0;
            }
            dVar = new h50.d(i11, i12, -1);
        } else {
            if (i11 < 0) {
                i11 = 0;
            }
            int length = charSequence.length();
            if (i12 > length) {
                i12 = length;
            }
            dVar = new h50.f(i11, i12, 1);
        }
        boolean z12 = charSequence instanceof String;
        int i13 = dVar.f22036d;
        int i14 = dVar.f22035c;
        int i15 = dVar.f22034b;
        if (!z12 || !(charSequence2 instanceof String)) {
            boolean z13 = z5;
            if ((i13 > 0 && i15 <= i14) || (i13 < 0 && i14 <= i15)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z14 = z13;
                    z13 = z14;
                    if (z(charSequence4, 0, charSequence3, i15, charSequence2.length(), z14)) {
                        return i15;
                    }
                    if (i15 != i14) {
                        i15 += i13;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    }
                }
            }
        } else if ((i13 > 0 && i15 <= i14) || (i13 < 0 && i14 <= i15)) {
            int i16 = i15;
            while (true) {
                String str = (String) charSequence2;
                boolean z15 = z5;
                if (y(0, i16, str.length(), str, (String) charSequence, z15)) {
                    return i16;
                }
                if (i16 != i14) {
                    i16 += i13;
                    z5 = z15;
                }
            }
        }
        return -1;
    }

    public static int p(char c8, int i11, int i12, CharSequence charSequence) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return !(charSequence instanceof String) ? r(charSequence, new char[]{c8}, i11, false) : ((String) charSequence).indexOf(c8, i11);
    }

    public static /* synthetic */ int q(CharSequence charSequence, String str, int i11, boolean z5, int i12) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            z5 = false;
        }
        return n(charSequence, str, i11, z5);
    }

    public static final int r(CharSequence charSequence, char[] chars, int i11, boolean z5) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        if (!z5 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(p40.i.u(chars), i11);
        }
        if (i11 < 0) {
            i11 = 0;
        }
        int iM = m(charSequence);
        if (i11 > iM) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i11);
            int length = chars.length;
            int i12 = 0;
            while (true) {
                if (i12 < length) {
                    if (t0.b(chars[i12], cCharAt, z5)) {
                        return i11;
                    }
                    i12++;
                }
            }
            if (i11 == iM) {
                return -1;
            }
            i11++;
        }
    }

    public static boolean s(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (!t0.c(charSequence.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    public static int t(int i11, String str, String string) {
        int iM = (i11 & 2) != 0 ? m(str) : 0;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        return str == null ? o(str, string, iM, 0, false, true) : str.lastIndexOf(string, iM);
    }

    public static int u(String str, int i11, int i12, char c8) {
        if ((i12 & 2) != 0) {
            i11 = m(str);
        }
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str != null) {
            return str.lastIndexOf(c8, i11);
        }
        char[] chars = {c8};
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        if (str != null) {
            return str.lastIndexOf(p40.i.u(chars), i11);
        }
        int iM = m(str);
        if (i11 > iM) {
            i11 = iM;
        }
        while (-1 < i11) {
            if (t0.b(chars[0], str.charAt(i11), false)) {
                return i11;
            }
            i11--;
        }
        return -1;
    }

    public static final void v(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        throw new NumberFormatException(df.f.g('\'', "Invalid number format: '", input));
    }

    public static String w(int i11, String str) {
        CharSequence charSequenceSubSequence;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(a2.b.f(i11, "Desired length ", " is less than zero."));
        }
        if (i11 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb2 = new StringBuilder(i11);
            sb2.append((CharSequence) str);
            int length = i11 - str.length();
            int i12 = 1;
            if (1 <= length) {
                while (true) {
                    sb2.append(' ');
                    if (i12 == length) {
                        break;
                    }
                    i12++;
                }
            }
            charSequenceSubSequence = sb2;
        }
        return charSequenceSubSequence.toString();
    }

    public static boolean y(int i11, int i12, int i13, String str, String other, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return !z5 ? str.regionMatches(i11, other, i12, i13) : str.regionMatches(z5, i11, other, i12, i13);
    }

    public static final boolean z(CharSequence charSequence, int i11, CharSequence other, int i12, int i13, boolean z5) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i12 < 0 || i11 < 0 || i11 > charSequence.length() - i13 || i12 > other.length() - i13) {
            return false;
        }
        for (int i14 = 0; i14 < i13; i14++) {
            if (!t0.b(charSequence.charAt(i11 + i14), other.charAt(i12 + i14), z5)) {
                return false;
            }
        }
        return true;
    }

    public static String x(int i11, String str) {
        CharSequence charSequenceSubSequence;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(a2.b.f(i11, AZrwAcPg.antuPEecyYPOxs, " is less than zero."));
        }
        if (i11 <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb2 = new StringBuilder(i11);
            int length = i11 - str.length();
            int i12 = 1;
            if (1 <= length) {
                while (true) {
                    sb2.append('0');
                    if (i12 == length) {
                        break;
                    }
                    i12++;
                }
            }
            sb2.append((CharSequence) str);
            charSequenceSubSequence = sb2;
        }
        return charSequenceSubSequence.toString();
    }
}
