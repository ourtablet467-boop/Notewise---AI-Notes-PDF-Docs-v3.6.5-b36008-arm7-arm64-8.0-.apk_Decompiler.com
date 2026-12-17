package ma;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TimeZone f28718a = TimeZone.getTimeZone("UTC");

    /* JADX WARN: Code duplicated, block: B:100:0x0229  */
    /* JADX WARN: Code duplicated, block: B:64:0x0119 A[Catch: IllegalArgumentException -> 0x0054, IndexOutOfBoundsException -> 0x0057, TRY_LEAVE, TryCatch #2 {IllegalArgumentException -> 0x0054, IndexOutOfBoundsException -> 0x0057, blocks: (B:3:0x0004, B:5:0x001a, B:6:0x001c, B:8:0x0028, B:9:0x002a, B:11:0x003c, B:13:0x0042, B:21:0x0068, B:23:0x007a, B:24:0x007c, B:26:0x0088, B:27:0x008b, B:29:0x0091, B:33:0x009b, B:38:0x00b1, B:40:0x00bb, B:41:0x00bf, B:43:0x00c5, B:48:0x00d6, B:51:0x00e3, B:62:0x0113, B:64:0x0119, B:89:0x01cd, B:72:0x012d, B:73:0x0148, B:74:0x0149, B:76:0x0155, B:77:0x0166, B:79:0x0173, B:82:0x017c, B:84:0x019b, B:87:0x01aa, B:88:0x01cc, B:91:0x020a, B:92:0x0211, B:55:0x00f3, B:56:0x00f6, B:50:0x00df), top: B:103:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0121  */
    /* JADX WARN: Code duplicated, block: B:68:0x0124  */
    /* JADX WARN: Code duplicated, block: B:76:0x0155 A[Catch: IllegalArgumentException -> 0x0054, IndexOutOfBoundsException -> 0x0057, TryCatch #2 {IllegalArgumentException -> 0x0054, IndexOutOfBoundsException -> 0x0057, blocks: (B:3:0x0004, B:5:0x001a, B:6:0x001c, B:8:0x0028, B:9:0x002a, B:11:0x003c, B:13:0x0042, B:21:0x0068, B:23:0x007a, B:24:0x007c, B:26:0x0088, B:27:0x008b, B:29:0x0091, B:33:0x009b, B:38:0x00b1, B:40:0x00bb, B:41:0x00bf, B:43:0x00c5, B:48:0x00d6, B:51:0x00e3, B:62:0x0113, B:64:0x0119, B:89:0x01cd, B:72:0x012d, B:73:0x0148, B:74:0x0149, B:76:0x0155, B:77:0x0166, B:79:0x0173, B:82:0x017c, B:84:0x019b, B:87:0x01aa, B:88:0x01cc, B:91:0x020a, B:92:0x0211, B:55:0x00f3, B:56:0x00f6, B:50:0x00df), top: B:103:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x020a A[Catch: IllegalArgumentException -> 0x0054, IndexOutOfBoundsException -> 0x0057, TryCatch #2 {IllegalArgumentException -> 0x0054, IndexOutOfBoundsException -> 0x0057, blocks: (B:3:0x0004, B:5:0x001a, B:6:0x001c, B:8:0x0028, B:9:0x002a, B:11:0x003c, B:13:0x0042, B:21:0x0068, B:23:0x007a, B:24:0x007c, B:26:0x0088, B:27:0x008b, B:29:0x0091, B:33:0x009b, B:38:0x00b1, B:40:0x00bb, B:41:0x00bf, B:43:0x00c5, B:48:0x00d6, B:51:0x00e3, B:62:0x0113, B:64:0x0119, B:89:0x01cd, B:72:0x012d, B:73:0x0148, B:74:0x0149, B:76:0x0155, B:77:0x0166, B:79:0x0173, B:82:0x017c, B:84:0x019b, B:87:0x01aa, B:88:0x01cc, B:91:0x020a, B:92:0x0211, B:55:0x00f3, B:56:0x00f6, B:50:0x00df), top: B:103:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0214  */
    /* JADX WARN: Code duplicated, block: B:95:0x0217  */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0155, please report this as an issue */
    public static Date a(String str, ParsePosition parsePosition) throws ParseException {
        String strL;
        String message;
        int i11;
        int i12;
        int iB;
        int iB2;
        char cCharAt;
        TimeZone timeZone;
        String strSubstring;
        int length;
        String str2;
        String id2;
        char cCharAt2;
        int length2;
        try {
            int index = parsePosition.getIndex();
            int i13 = index + 4;
            int iB3 = b(index, i13, str);
            if (c(str, i13, '-')) {
                i13 = index + 5;
            }
            int i14 = i13 + 2;
            int iB4 = b(i13, i14, str);
            if (c(str, i14, '-')) {
                i14 = i13 + 3;
            }
            int i15 = i14 + 2;
            int iB5 = b(i14, i15, str);
            boolean zC = c(str, i15, 'T');
            if (!zC && str.length() <= i15) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iB3, iB4 - 1, iB5);
                gregorianCalendar.setLenient(false);
                parsePosition.setIndex(i15);
                return gregorianCalendar.getTime();
            }
            if (zC) {
                int i16 = i14 + 5;
                int iB6 = b(i14 + 3, i16, str);
                if (c(str, i16, ':')) {
                    i16 = i14 + 6;
                }
                int i17 = i16 + 2;
                int iB7 = b(i16, i17, str);
                if (c(str, i17, ':')) {
                    i17 = i16 + 3;
                }
                if (str.length() <= i17 || (cCharAt2 = str.charAt(i17)) == 'Z' || cCharAt2 == '+' || cCharAt2 == '-') {
                    i15 = i17;
                    i11 = iB6;
                    i12 = iB7;
                } else {
                    int i18 = i17 + 2;
                    iB2 = b(i17, i18, str);
                    if (iB2 > 59 && iB2 < 63) {
                        iB2 = 59;
                    }
                    if (c(str, i18, '.')) {
                        int i19 = i17 + 3;
                        int i21 = i17 + 4;
                        while (true) {
                            if (i21 >= str.length()) {
                                length2 = str.length();
                                break;
                            }
                            char cCharAt3 = str.charAt(i21);
                            if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                                i21++;
                            }
                            length2 = i21;
                            break;
                        }
                        int iMin = Math.min(length2, i17 + 6);
                        iB = b(i19, iMin, str);
                        int i22 = iMin - i19;
                        if (i22 == 1) {
                            iB *= 100;
                        } else if (i22 == 2) {
                            iB *= 10;
                        }
                        i11 = iB6;
                        i15 = length2;
                        i12 = iB7;
                    } else {
                        i11 = iB6;
                        i15 = i18;
                        i12 = iB7;
                        iB = 0;
                    }
                }
                if (str.length() > i15) {
                    throw new IllegalArgumentException("No time zone indicator");
                }
                cCharAt = str.charAt(i15);
                timeZone = f28718a;
                if (cCharAt == 'Z') {
                    length = i15 + 1;
                } else {
                    if (cCharAt == '+' && cCharAt != '-') {
                        throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt + "'");
                    }
                    strSubstring = str.substring(i15);
                    if (strSubstring.length() < 5) {
                        strSubstring = strSubstring + "00";
                    }
                    length = i15 + strSubstring.length();
                    if (!strSubstring.equals("+0000") && !strSubstring.equals("+00:00")) {
                        str2 = "GMT" + strSubstring;
                        timeZone = TimeZone.getTimeZone(str2);
                        id2 = timeZone.getID();
                        if (!id2.equals(str2) && !id2.replace(":", "").equals(str2)) {
                            throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str2 + " given, resolves to " + timeZone.getID());
                        }
                    }
                }
                GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                gregorianCalendar2.setLenient(false);
                gregorianCalendar2.set(1, iB3);
                gregorianCalendar2.set(2, iB4 - 1);
                gregorianCalendar2.set(5, iB5);
                gregorianCalendar2.set(11, i11);
                gregorianCalendar2.set(12, i12);
                gregorianCalendar2.set(13, iB2);
                gregorianCalendar2.set(14, iB);
                parsePosition.setIndex(length);
                return gregorianCalendar2.getTime();
            }
            i11 = 0;
            i12 = 0;
            iB = 0;
            iB2 = 0;
            if (str.length() > i15) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            cCharAt = str.charAt(i15);
            timeZone = f28718a;
            if (cCharAt == 'Z') {
                length = i15 + 1;
            } else {
                if (cCharAt == '+') {
                }
                strSubstring = str.substring(i15);
                if (strSubstring.length() < 5) {
                    strSubstring = strSubstring + "00";
                }
                length = i15 + strSubstring.length();
                if (!strSubstring.equals("+0000")) {
                    str2 = "GMT" + strSubstring;
                    timeZone = TimeZone.getTimeZone(str2);
                    id2 = timeZone.getID();
                    if (!id2.equals(str2)) {
                        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str2 + " given, resolves to " + timeZone.getID());
                    }
                }
            }
            GregorianCalendar gregorianCalendar3 = new GregorianCalendar(timeZone);
            gregorianCalendar3.setLenient(false);
            gregorianCalendar3.set(1, iB3);
            gregorianCalendar3.set(2, iB4 - 1);
            gregorianCalendar3.set(5, iB5);
            gregorianCalendar3.set(11, i11);
            gregorianCalendar3.set(12, i12);
            gregorianCalendar3.set(13, iB2);
            gregorianCalendar3.set(14, iB);
            parsePosition.setIndex(length);
            return gregorianCalendar3.getTime();
        } catch (IllegalArgumentException e10) {
            e = e10;
            if (str == null) {
                strL = null;
            } else {
                strL = df.f.l("\"", str, "\"");
            }
            message = e.getMessage();
            if (message != null || message.isEmpty()) {
                message = df.f.l("(", e.getClass().getName(), ")");
            }
            ParseException parseException = new ParseException(k2.a.W("Failed to parse date [", strL, "]: ", message), parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
            if (str == null) {
                strL = null;
            } else {
                strL = df.f.l("\"", str, "\"");
            }
            message = e.getMessage();
            if (message != null) {
                message = df.f.l("(", e.getClass().getName(), ")");
            } else {
                message = df.f.l("(", e.getClass().getName(), ")");
            }
            ParseException parseException2 = new ParseException(k2.a.W("Failed to parse date [", strL, "]: ", message), parsePosition.getIndex());
            parseException2.initCause(e);
            throw parseException2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static int b(int i11, int i12, String str) {
        int i13;
        int i14;
        if (i11 < 0 || i12 > str.length() || i11 > i12) {
            throw new NumberFormatException(str);
        }
        if (i11 < i12) {
            i14 = i11 + 1;
            int iDigit = Character.digit(str.charAt(i11), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: ".concat(String.valueOf(str.substring(i11, i12))));
            }
            i13 = -iDigit;
        } else {
            i13 = 0;
            i14 = i11;
        }
        while (i14 < i12) {
            int i15 = i14 + 1;
            int iDigit2 = Character.digit(str.charAt(i14), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: ".concat(String.valueOf(str.substring(i11, i12))));
            }
            i13 = (i13 * 10) - iDigit2;
            i14 = i15;
        }
        return -i13;
    }

    public static boolean c(String str, int i11, char c8) {
        return i11 < str.length() && str.charAt(i11) == c8;
    }
}
