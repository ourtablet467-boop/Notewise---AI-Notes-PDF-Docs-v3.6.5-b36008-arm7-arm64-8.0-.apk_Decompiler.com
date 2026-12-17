package fi;

import com.huawei.hms.network.embedded.r6;
import df.f;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f19311a = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f19312b;

    static {
        String[] strArr = {"ac", "co", "com", "ed", "edu", "go", "gouv", "gov", "info", "lg", "ne", "net", "or", "org"};
        f19312b = strArr;
        Arrays.sort(strArr);
    }

    /* JADX WARN: Code duplicated, block: B:173:0x034c  */
    /* JADX WARN: Code duplicated, block: B:176:0x035a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0366  */
    /* JADX WARN: Code duplicated, block: B:181:0x036f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0375  */
    /* JADX WARN: Code duplicated, block: B:188:0x0383  */
    /* JADX WARN: Code duplicated, block: B:190:0x0389  */
    /* JADX WARN: Code duplicated, block: B:193:0x0390  */
    /* JADX WARN: Code duplicated, block: B:194:0x0392  */
    /* JADX WARN: Code duplicated, block: B:215:0x039f A[EDGE_INSN: B:215:0x039f->B:198:0x039f BREAK  A[LOOP:2: B:154:0x02e2->B:221:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x039d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:? A[LOOP:2: B:154:0x02e2->B:221:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0377 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x038b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final void a(String str, X509Certificate x509Certificate) throws SSLException {
        int i11;
        int i12;
        String str2;
        char[] cArr;
        char c8;
        int i13;
        char c11;
        String[] strArr;
        Collection<List<?>> subjectAlternativeNames;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        b bVar = new b(x509Certificate.getSubjectX500Principal(), 0);
        bVar.f19306c = 0;
        bVar.f19307d = 0;
        bVar.f19308e = 0;
        bVar.f19309f = 0;
        String str3 = bVar.f19304a;
        bVar.f19310g = str3.toCharArray();
        List arrayList = Collections.EMPTY_LIST;
        String strC = bVar.c();
        if (strC == null) {
            i11 = 1;
            i12 = 2;
            break;
        }
        while (true) {
            int i19 = bVar.f19306c;
            int i21 = bVar.f19305b;
            if (i19 >= i21) {
                i11 = 1;
                i12 = 2;
                break;
            }
            char c12 = bVar.f19310g[i19];
            i11 = 1;
            i12 = 2;
            if (c12 == '\"') {
                int i22 = i19 + 1;
                bVar.f19306c = i22;
                bVar.f19307d = i22;
                bVar.f19308e = i22;
                while (true) {
                    int i23 = bVar.f19306c;
                    if (i23 == i21) {
                        throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                    }
                    char[] cArr2 = bVar.f19310g;
                    char c13 = cArr2[i23];
                    if (c13 == '\"') {
                        bVar.f19306c = i23 + 1;
                        while (true) {
                            int i24 = bVar.f19306c;
                            if (i24 >= i21 || bVar.f19310g[i24] != ' ') {
                                break;
                            } else {
                                bVar.f19306c = i24 + 1;
                            }
                        }
                        char[] cArr3 = bVar.f19310g;
                        int i25 = bVar.f19307d;
                        str2 = new String(cArr3, i25, bVar.f19308e - i25);
                        break;
                    }
                    if (c13 == '\\') {
                        cArr2[bVar.f19308e] = bVar.b();
                    } else {
                        cArr2[bVar.f19308e] = c13;
                    }
                    bVar.f19306c++;
                    bVar.f19308e++;
                }
            } else if (c12 == '#') {
                if (i19 + 4 >= i21) {
                    throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                }
                bVar.f19307d = i19;
                bVar.f19306c = i19 + 1;
                while (true) {
                    int i26 = bVar.f19306c;
                    if (i26 == i21 || (c8 = (cArr = bVar.f19310g)[i26]) == '+' || c8 == ',' || c8 == ';') {
                        bVar.f19308e = i26;
                        break;
                    }
                    if (c8 == ' ') {
                        bVar.f19308e = i26;
                        bVar.f19306c = i26 + 1;
                        while (true) {
                            int i27 = bVar.f19306c;
                            if (i27 >= i21 || bVar.f19310g[i27] != ' ') {
                                break;
                            } else {
                                bVar.f19306c = i27 + 1;
                            }
                        }
                    } else {
                        if (c8 >= 'A' && c8 <= 'F') {
                            cArr[i26] = (char) (c8 + ' ');
                        }
                        bVar.f19306c = i26 + 1;
                    }
                }
                int i28 = bVar.f19308e;
                int i29 = bVar.f19307d;
                int i31 = i28 - i29;
                if (i31 < 5 || (i31 & 1) == 0) {
                    throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                }
                int i32 = i31 / 2;
                byte[] bArr = new byte[i32];
                int i33 = i29 + 1;
                for (int i34 = 0; i34 < i32; i34++) {
                    bArr[i34] = (byte) bVar.a(i33);
                    i33 += 2;
                }
                str2 = new String(bVar.f19310g, bVar.f19307d, i31);
            } else if (c12 != '+' && c12 != ',' && c12 != ';') {
                bVar.f19307d = i19;
                bVar.f19308e = i19;
                while (true) {
                    int i35 = bVar.f19306c;
                    if (i35 >= i21) {
                        char[] cArr4 = bVar.f19310g;
                        int i36 = bVar.f19307d;
                        str2 = new String(cArr4, i36, bVar.f19308e - i36);
                        break;
                    }
                    char[] cArr5 = bVar.f19310g;
                    char c14 = cArr5[i35];
                    if (c14 != ' ') {
                        if (c14 != ';') {
                            if (c14 == '\\') {
                                int i37 = bVar.f19308e;
                                bVar.f19308e = i37 + 1;
                                cArr5[i37] = bVar.b();
                                bVar.f19306c++;
                            } else if (c14 != '+' && c14 != ',') {
                                int i38 = bVar.f19308e;
                                bVar.f19308e = i38 + 1;
                                cArr5[i38] = c14;
                                bVar.f19306c = i35 + 1;
                            }
                        }
                        int i39 = bVar.f19307d;
                        str2 = new String(cArr5, i39, bVar.f19308e - i39);
                        break;
                    }
                    int i41 = bVar.f19308e;
                    bVar.f19309f = i41;
                    bVar.f19306c = i35 + 1;
                    bVar.f19308e = i41 + 1;
                    cArr5[i41] = ' ';
                    while (true) {
                        i13 = bVar.f19306c;
                        if (i13 >= i21) {
                            break;
                        }
                        char[] cArr6 = bVar.f19310g;
                        if (cArr6[i13] != ' ') {
                            break;
                        }
                        int i42 = bVar.f19308e;
                        bVar.f19308e = i42 + 1;
                        cArr6[i42] = ' ';
                        bVar.f19306c = i13 + 1;
                    }
                    if (i13 == i21 || (c11 = bVar.f19310g[i13]) == ',' || c11 == '+' || c11 == ';') {
                        char[] cArr7 = bVar.f19310g;
                        int i43 = bVar.f19307d;
                        str2 = new String(cArr7, i43, bVar.f19309f - i43);
                        break;
                    }
                }
            } else {
                str2 = "";
            }
            if ("cn".equalsIgnoreCase(strC)) {
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList();
                }
                arrayList.add(str2);
            }
            int i44 = bVar.f19306c;
            if (i44 >= i21) {
                break;
            }
            char c15 = bVar.f19310g[i44];
            if (c15 != ',' && c15 != ';' && c15 != '+') {
                throw new IllegalStateException("Malformed DN: ".concat(str3));
            }
            bVar.f19306c = i44 + 1;
            strC = bVar.c();
            if (strC == null) {
                throw new IllegalStateException("Malformed DN: ".concat(str3));
            }
        }
        String[] strArr2 = null;
        if (arrayList.isEmpty()) {
            strArr = null;
        } else {
            strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
        }
        LinkedList linkedList = new LinkedList();
        try {
            subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
        } catch (CertificateParsingException unused) {
            subjectAlternativeNames = null;
        }
        if (subjectAlternativeNames != null) {
            for (List<?> list : subjectAlternativeNames) {
                int i45 = i12;
                if (((Integer) list.get(0)).intValue() == i45) {
                    linkedList.add((String) list.get(i11));
                    i11 = 1;
                    i12 = 2;
                } else {
                    i12 = i45;
                    i11 = 1;
                }
            }
        }
        if (!linkedList.isEmpty()) {
            strArr2 = new String[linkedList.size()];
            linkedList.toArray(strArr2);
        }
        Arrays.toString(strArr);
        Arrays.toString(strArr2);
        LinkedList linkedList2 = new LinkedList();
        if (strArr == null || strArr.length <= 0) {
            i14 = 0;
        } else {
            i14 = 0;
            String str4 = strArr[0];
            if (str4 != null) {
                linkedList2.add(str4);
            }
        }
        if (strArr2 != null) {
            int length = strArr2.length;
            for (int i46 = i14; i46 < length; i46++) {
                String str5 = strArr2[i46];
                if (str5 != null) {
                    linkedList2.add(str5);
                }
            }
        }
        if (linkedList2.isEmpty()) {
            throw new SSLException(f.l("Certificate for <", str, "> doesn't contain CN or DNS subjectAlt"));
        }
        StringBuffer stringBuffer = new StringBuffer();
        String lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
        Iterator it = linkedList2.iterator();
        ?? Equals = i14;
        while (it.hasNext()) {
            String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ENGLISH);
            stringBuffer.append(" <");
            stringBuffer.append(lowerCase2);
            stringBuffer.append('>');
            if (it.hasNext()) {
                stringBuffer.append(" OR");
            }
            if (lowerCase2.startsWith(r6.b.f13499e) && lowerCase2.indexOf(46, 2) != -1) {
                int length2 = lowerCase2.length();
                if (length2 >= 7 && length2 <= 9) {
                    int i47 = length2 - 3;
                    if (lowerCase2.charAt(i47) == '.') {
                        if (Arrays.binarySearch(f19312b, lowerCase2.substring(2, i47)) < 0) {
                        }
                        if (Equals != 0) {
                            break;
                            break;
                        }
                    }
                    if (!f19311a.matcher(str).matches()) {
                        Equals = lowerCase.endsWith(lowerCase2.substring(1));
                        if (Equals != 0) {
                            i15 = i14;
                            i16 = i15;
                            while (i15 < lowerCase.length()) {
                                if (lowerCase.charAt(i15) == '.') {
                                    i16++;
                                }
                                i15++;
                            }
                            i17 = i14;
                            i18 = i17;
                            while (i17 < lowerCase2.length()) {
                                if (lowerCase2.charAt(i17) == '.') {
                                    i18++;
                                }
                                i17++;
                            }
                            if (i16 == i18) {
                                Equals = 1;
                            } else {
                                Equals = i14;
                            }
                        }
                    }
                    if (Equals != 0) {
                        break;
                        break;
                    }
                } else {
                    if (!f19311a.matcher(str).matches()) {
                        Equals = lowerCase.endsWith(lowerCase2.substring(1));
                        if (Equals != 0) {
                            i15 = i14;
                            i16 = i15;
                            while (i15 < lowerCase.length()) {
                                if (lowerCase.charAt(i15) == '.') {
                                    i16++;
                                }
                                i15++;
                            }
                            i17 = i14;
                            i18 = i17;
                            while (i17 < lowerCase2.length()) {
                                if (lowerCase2.charAt(i17) == '.') {
                                    i18++;
                                }
                                i17++;
                            }
                            if (i16 == i18) {
                                Equals = 1;
                            } else {
                                Equals = i14;
                            }
                        }
                    }
                    if (Equals != 0) {
                        break;
                    }
                }
            }
            Equals = lowerCase.equals(lowerCase2);
            if (Equals != 0) {
                break;
                break;
            }
        }
        if (Equals != 0) {
            return;
        }
        throw new SSLException("hostname in certificate didn't match: <" + str + "> !=" + ((Object) stringBuffer));
    }
}
