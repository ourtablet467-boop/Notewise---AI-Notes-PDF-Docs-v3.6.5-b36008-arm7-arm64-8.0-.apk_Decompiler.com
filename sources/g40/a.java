package g40;

import com.huawei.agconnect.config.naP.hQxdeJovh;
import df.f;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TimeZone f19913a = TimeZone.getTimeZone("UTC");

    public static boolean a(String str, int i11, char c8) {
        return i11 < str.length() && str.charAt(i11) == c8;
    }

    public static int c(String str, int i11, int i12) {
        int i13;
        int i14;
        if (i11 < 0 || i12 > str.length() || i11 > i12) {
            throw new NumberFormatException(str);
        }
        if (i11 < i12) {
            i14 = i11 + 1;
            int iDigit = Character.digit(str.charAt(i11), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i11, i12));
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
                throw new NumberFormatException("Invalid number: " + str.substring(i11, i12));
            }
            i13 = (i13 * 10) - iDigit2;
            i14 = i15;
        }
        return -i13;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f8 A[Catch: IllegalArgumentException -> 0x00ba, NumberFormatException -> 0x00bd, IndexOutOfBoundsException -> 0x00c0, TRY_LEAVE, TryCatch #2 {IllegalArgumentException -> 0x00ba, IndexOutOfBoundsException -> 0x00c0, NumberFormatException -> 0x00bd, blocks: (B:3:0x0006, B:5:0x0019, B:6:0x001b, B:8:0x0028, B:9:0x002a, B:11:0x0039, B:13:0x003f, B:17:0x0054, B:19:0x0064, B:20:0x0066, B:22:0x0072, B:23:0x0074, B:25:0x007a, B:29:0x0084, B:34:0x0094, B:36:0x009c, B:37:0x00a0, B:39:0x00a6, B:44:0x00b3, B:53:0x00c7, B:64:0x00f2, B:66:0x00f8, B:92:0x01a9, B:75:0x010c, B:76:0x0125, B:77:0x0126, B:79:0x0136, B:80:0x0147, B:82:0x014f, B:85:0x0158, B:87:0x0177, B:90:0x0186, B:91:0x01a8, B:94:0x01db, B:95:0x01e2, B:57:0x00d7, B:58:0x00da, B:52:0x00c3), top: B:103:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0100  */
    /* JADX WARN: Code duplicated, block: B:70:0x0103  */
    /* JADX WARN: Code duplicated, block: B:79:0x0136 A[Catch: IllegalArgumentException -> 0x00ba, NumberFormatException -> 0x00bd, IndexOutOfBoundsException -> 0x00c0, TryCatch #2 {IllegalArgumentException -> 0x00ba, IndexOutOfBoundsException -> 0x00c0, NumberFormatException -> 0x00bd, blocks: (B:3:0x0006, B:5:0x0019, B:6:0x001b, B:8:0x0028, B:9:0x002a, B:11:0x0039, B:13:0x003f, B:17:0x0054, B:19:0x0064, B:20:0x0066, B:22:0x0072, B:23:0x0074, B:25:0x007a, B:29:0x0084, B:34:0x0094, B:36:0x009c, B:37:0x00a0, B:39:0x00a6, B:44:0x00b3, B:53:0x00c7, B:64:0x00f2, B:66:0x00f8, B:92:0x01a9, B:75:0x010c, B:76:0x0125, B:77:0x0126, B:79:0x0136, B:80:0x0147, B:82:0x014f, B:85:0x0158, B:87:0x0177, B:90:0x0186, B:91:0x01a8, B:94:0x01db, B:95:0x01e2, B:57:0x00d7, B:58:0x00da, B:52:0x00c3), top: B:103:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01db A[Catch: IllegalArgumentException -> 0x00ba, NumberFormatException -> 0x00bd, IndexOutOfBoundsException -> 0x00c0, TryCatch #2 {IllegalArgumentException -> 0x00ba, IndexOutOfBoundsException -> 0x00c0, NumberFormatException -> 0x00bd, blocks: (B:3:0x0006, B:5:0x0019, B:6:0x001b, B:8:0x0028, B:9:0x002a, B:11:0x0039, B:13:0x003f, B:17:0x0054, B:19:0x0064, B:20:0x0066, B:22:0x0072, B:23:0x0074, B:25:0x007a, B:29:0x0084, B:34:0x0094, B:36:0x009c, B:37:0x00a0, B:39:0x00a6, B:44:0x00b3, B:53:0x00c7, B:64:0x00f2, B:66:0x00f8, B:92:0x01a9, B:75:0x010c, B:76:0x0125, B:77:0x0126, B:79:0x0136, B:80:0x0147, B:82:0x014f, B:85:0x0158, B:87:0x0177, B:90:0x0186, B:91:0x01a8, B:94:0x01db, B:95:0x01e2, B:57:0x00d7, B:58:0x00da, B:52:0x00c3), top: B:103:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01ef  */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x01f5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x0136, please report this as an issue */
    public static Date b(String str, ParsePosition parsePosition) throws ParseException {
        String message;
        int i11;
        int i12;
        int iC;
        int iC2;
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
            int iC3 = c(str, index, i13);
            if (a(str, i13, '-')) {
                i13 = index + 5;
            }
            int i14 = i13 + 2;
            int iC4 = c(str, i13, i14);
            if (a(str, i14, '-')) {
                i14 = i13 + 3;
            }
            int i15 = i14 + 2;
            int iC5 = c(str, i14, i15);
            boolean zA = a(str, i15, 'T');
            if (!zA && str.length() <= i15) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iC3, iC4 - 1, iC5);
                parsePosition.setIndex(i15);
                return gregorianCalendar.getTime();
            }
            if (zA) {
                int i16 = i14 + 5;
                int iC6 = c(str, i14 + 3, i16);
                if (a(str, i16, ':')) {
                    i16 = i14 + 6;
                }
                int i17 = i16 + 2;
                int iC7 = c(str, i16, i17);
                if (a(str, i17, ':')) {
                    i17 = i16 + 3;
                }
                if (str.length() <= i17 || (cCharAt2 = str.charAt(i17)) == 'Z' || cCharAt2 == '+' || cCharAt2 == '-') {
                    i15 = i17;
                    i11 = iC6;
                    i12 = iC7;
                } else {
                    int i18 = i17 + 2;
                    iC2 = c(str, i17, i18);
                    if (iC2 > 59 && iC2 < 63) {
                        iC2 = 59;
                    }
                    if (a(str, i18, '.')) {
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
                        iC = c(str, i19, iMin);
                        int i22 = iMin - i19;
                        if (i22 == 1) {
                            iC *= 100;
                        } else if (i22 == 2) {
                            iC *= 10;
                        }
                        i11 = iC6;
                        i15 = length2;
                        i12 = iC7;
                    } else {
                        i11 = iC6;
                        i15 = i18;
                        i12 = iC7;
                        iC = 0;
                    }
                }
                if (str.length() > i15) {
                    throw new IllegalArgumentException("No time zone indicator");
                }
                cCharAt = str.charAt(i15);
                timeZone = f19913a;
                if (cCharAt == 'Z') {
                    length = i15 + 1;
                } else {
                    if (cCharAt == '+' && cCharAt != '-') {
                        throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt + "'");
                    }
                    strSubstring = str.substring(i15);
                    length = i15 + strSubstring.length();
                    if (strSubstring.length() == 3) {
                        strSubstring = strSubstring + "00";
                    }
                    if (!"+0000".equals(strSubstring) && !"+00:00".equals(strSubstring)) {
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
                gregorianCalendar2.set(1, iC3);
                gregorianCalendar2.set(2, iC4 - 1);
                gregorianCalendar2.set(5, iC5);
                gregorianCalendar2.set(11, i11);
                gregorianCalendar2.set(12, i12);
                gregorianCalendar2.set(13, iC2);
                gregorianCalendar2.set(14, iC);
                parsePosition.setIndex(length);
                return gregorianCalendar2.getTime();
            }
            i11 = 0;
            i12 = 0;
            iC = 0;
            iC2 = 0;
            if (str.length() > i15) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            cCharAt = str.charAt(i15);
            timeZone = f19913a;
            if (cCharAt == 'Z') {
                length = i15 + 1;
            } else {
                if (cCharAt == '+') {
                }
                strSubstring = str.substring(i15);
                length = i15 + strSubstring.length();
                if (strSubstring.length() == 3) {
                    strSubstring = strSubstring + "00";
                }
                if (!"+0000".equals(strSubstring)) {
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
            gregorianCalendar3.set(1, iC3);
            gregorianCalendar3.set(2, iC4 - 1);
            gregorianCalendar3.set(5, iC5);
            gregorianCalendar3.set(11, i11);
            gregorianCalendar3.set(12, i12);
            gregorianCalendar3.set(13, iC2);
            gregorianCalendar3.set(14, iC);
            parsePosition.setIndex(length);
            return gregorianCalendar3.getTime();
        } catch (IllegalArgumentException e10) {
            e = e10;
            String strL = f.l("\"", str, "'");
            message = e.getMessage();
            if (message != null || message.isEmpty()) {
                message = hQxdeJovh.WEYJNzFEyMHeoFn + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException(k2.a.W("Failed to parse date [", strL, "]: ", message), parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
            String strL2 = f.l("\"", str, "'");
            message = e.getMessage();
            if (message != null) {
                message = hQxdeJovh.WEYJNzFEyMHeoFn + e.getClass().getName() + ")";
            } else {
                message = hQxdeJovh.WEYJNzFEyMHeoFn + e.getClass().getName() + ")";
            }
            ParseException parseException2 = new ParseException(k2.a.W("Failed to parse date [", strL2, "]: ", message), parsePosition.getIndex());
            parseException2.initCause(e);
            throw parseException2;
        } catch (NumberFormatException e12) {
            e = e12;
            String strL3 = f.l("\"", str, "'");
            message = e.getMessage();
            if (message != null) {
                message = hQxdeJovh.WEYJNzFEyMHeoFn + e.getClass().getName() + ")";
            } else {
                message = hQxdeJovh.WEYJNzFEyMHeoFn + e.getClass().getName() + ")";
            }
            ParseException parseException3 = new ParseException(k2.a.W("Failed to parse date [", strL3, "]: ", message), parsePosition.getIndex());
            parseException3.initCause(e);
            throw parseException3;
        }
    }
}
