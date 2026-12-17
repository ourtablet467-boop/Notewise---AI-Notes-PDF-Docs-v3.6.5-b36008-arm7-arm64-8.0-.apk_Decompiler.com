package j00;

import com.huawei.hms.network.embedded.r6;
import io.ably.lib.rest.Auth;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements HostnameVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f24409a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f24410b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    public static List a(X509Certificate x509Certificate, int i11) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.EMPTY_LIST;
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i11 && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    public static boolean b(String str, X509Certificate x509Certificate) {
        boolean z5;
        boolean z11;
        String str2;
        char[] cArr;
        char c8;
        int i11;
        char c11;
        boolean z12 = false;
        boolean z13 = true;
        if (f24410b.matcher(str).matches()) {
            List listA = a(x509Certificate, 7);
            int size = listA.size();
            for (int i12 = 0; i12 < size; i12++) {
                if (str.equalsIgnoreCase((String) listA.get(i12))) {
                    return true;
                }
            }
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        char c12 = 2;
        List listA2 = a(x509Certificate, 2);
        int size2 = listA2.size();
        int i13 = 0;
        boolean z14 = false;
        while (i13 < size2) {
            if (c(lowerCase, (String) listA2.get(i13))) {
                return true;
            }
            i13++;
            z14 = true;
        }
        if (!z14) {
            fi.b bVar = new fi.b(x509Certificate.getSubjectX500Principal(), 1);
            bVar.f19306c = 0;
            bVar.f19307d = 0;
            bVar.f19308e = 0;
            bVar.f19309f = 0;
            String str3 = bVar.f19304a;
            bVar.f19310g = str3.toCharArray();
            String strF = bVar.f();
            String str4 = null;
            if (strF == null) {
                z5 = z12;
            } else {
                while (true) {
                    int i14 = bVar.f19306c;
                    int i15 = bVar.f19305b;
                    if (i14 == i15) {
                        break;
                    }
                    char c13 = bVar.f19310g[i14];
                    char c14 = c12;
                    z5 = z12;
                    if (c13 == '\"') {
                        z11 = z13;
                        int i16 = i14 + 1;
                        bVar.f19306c = i16;
                        bVar.f19307d = i16;
                        bVar.f19308e = i16;
                        while (true) {
                            int i17 = bVar.f19306c;
                            if (i17 == i15) {
                                throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                            }
                            char[] cArr2 = bVar.f19310g;
                            char c15 = cArr2[i17];
                            if (c15 == '\"') {
                                bVar.f19306c = i17 + 1;
                                while (true) {
                                    int i18 = bVar.f19306c;
                                    if (i18 >= i15 || bVar.f19310g[i18] != ' ') {
                                        break;
                                    }
                                    bVar.f19306c = i18 + 1;
                                }
                                char[] cArr3 = bVar.f19310g;
                                int i19 = bVar.f19307d;
                                str2 = new String(cArr3, i19, bVar.f19308e - i19);
                                break;
                            }
                            if (c15 == '\\') {
                                cArr2[bVar.f19308e] = bVar.e();
                            } else {
                                cArr2[bVar.f19308e] = c15;
                            }
                            bVar.f19306c++;
                            bVar.f19308e++;
                        }
                    } else if (c13 == '#') {
                        z11 = z13;
                        if (i14 + 4 >= i15) {
                            throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                        }
                        bVar.f19307d = i14;
                        bVar.f19306c = i14 + 1;
                        while (true) {
                            int i21 = bVar.f19306c;
                            if (i21 == i15 || (c8 = (cArr = bVar.f19310g)[i21]) == '+' || c8 == ',' || c8 == ';') {
                                bVar.f19308e = i21;
                                break;
                            }
                            if (c8 == ' ') {
                                bVar.f19308e = i21;
                                bVar.f19306c = i21 + 1;
                                while (true) {
                                    int i22 = bVar.f19306c;
                                    if (i22 >= i15 || bVar.f19310g[i22] != ' ') {
                                        break;
                                    }
                                    bVar.f19306c = i22 + 1;
                                }
                            } else {
                                if (c8 >= 'A' && c8 <= 'F') {
                                    cArr[i21] = (char) (c8 + ' ');
                                }
                                bVar.f19306c = i21 + 1;
                            }
                        }
                        int i23 = bVar.f19308e;
                        int i24 = bVar.f19307d;
                        int i25 = i23 - i24;
                        if (i25 < 5 || (i25 & 1) == 0) {
                            throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                        }
                        int i26 = i25 / 2;
                        byte[] bArr = new byte[i26];
                        int i27 = i24 + 1;
                        for (?? r12 = z5; r12 < i26; r12++) {
                            bArr[r12] = (byte) bVar.d(i27);
                            i27 += 2;
                        }
                        str2 = new String(bVar.f19310g, bVar.f19307d, i25);
                    } else if (c13 == '+' || c13 == ',' || c13 == ';') {
                        z11 = z13;
                        str2 = "";
                    } else {
                        bVar.f19307d = i14;
                        bVar.f19308e = i14;
                        while (true) {
                            int i28 = bVar.f19306c;
                            if (i28 >= i15) {
                                char[] cArr4 = bVar.f19310g;
                                int i29 = bVar.f19307d;
                                str2 = new String(cArr4, i29, bVar.f19308e - i29);
                                z11 = z13;
                            } else {
                                char[] cArr5 = bVar.f19310g;
                                char c16 = cArr5[i28];
                                if (c16 != ' ') {
                                    if (c16 != ';') {
                                        if (c16 == '\\') {
                                            z11 = z13;
                                            int i31 = bVar.f19308e;
                                            bVar.f19308e = i31 + 1;
                                            cArr5[i31] = bVar.e();
                                            bVar.f19306c++;
                                        } else if (c16 != '+' && c16 != ',') {
                                            int i32 = bVar.f19308e;
                                            z11 = z13;
                                            bVar.f19308e = i32 + 1;
                                            cArr5[i32] = c16;
                                            bVar.f19306c = i28 + 1;
                                        }
                                        z13 = z11;
                                    }
                                    z11 = z13;
                                    int i33 = bVar.f19307d;
                                    str2 = new String(cArr5, i33, bVar.f19308e - i33);
                                } else {
                                    z11 = z13;
                                    int i34 = bVar.f19308e;
                                    bVar.f19309f = i34;
                                    bVar.f19306c = i28 + 1;
                                    bVar.f19308e = i34 + 1;
                                    cArr5[i34] = ' ';
                                    while (true) {
                                        i11 = bVar.f19306c;
                                        if (i11 >= i15) {
                                            break;
                                        }
                                        char[] cArr6 = bVar.f19310g;
                                        if (cArr6[i11] != ' ') {
                                            break;
                                        }
                                        int i35 = bVar.f19308e;
                                        bVar.f19308e = i35 + 1;
                                        cArr6[i35] = ' ';
                                        bVar.f19306c = i11 + 1;
                                    }
                                    if (i11 == i15 || (c11 = bVar.f19310g[i11]) == ',' || c11 == '+' || c11 == ';') {
                                        char[] cArr7 = bVar.f19310g;
                                        int i36 = bVar.f19307d;
                                        str2 = new String(cArr7, i36, bVar.f19309f - i36);
                                    } else {
                                        z13 = z11;
                                    }
                                }
                            }
                        }
                    }
                    if ("cn".equalsIgnoreCase(strF)) {
                        str4 = str2;
                    } else {
                        int i37 = bVar.f19306c;
                        if (i37 < i15) {
                            char c17 = bVar.f19310g[i37];
                            if (c17 != ',' && c17 != ';' && c17 != '+') {
                                throw new IllegalStateException("Malformed DN: ".concat(str3));
                            }
                            bVar.f19306c = i37 + 1;
                            strF = bVar.f();
                            if (strF == null) {
                                throw new IllegalStateException("Malformed DN: ".concat(str3));
                            }
                            c12 = c14;
                            z12 = z5;
                            z13 = z11;
                        }
                    }
                }
                z5 = z12;
            }
            return str4 != null ? c(lowerCase, str4) : z5;
        }
        return false;
    }

    public static boolean c(String str, String str2) {
        if (str == null || str.length() == 0 || str.startsWith(".") || str.endsWith("..") || str2 == null || str2.length() == 0 || str2.startsWith(".") || str2.endsWith("..")) {
            return false;
        }
        if (!str.endsWith(".")) {
            str = str.concat(".");
        }
        if (!str2.endsWith(".")) {
            str2 = str2.concat(".");
        }
        String lowerCase = str2.toLowerCase(Locale.US);
        if (!lowerCase.contains(Auth.WILDCARD_CLIENTID)) {
            return str.equals(lowerCase);
        }
        if (!lowerCase.startsWith(r6.b.f13499e) || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || r6.b.f13499e.equals(lowerCase)) {
            return false;
        }
        String strSubstring = lowerCase.substring(1);
        if (!str.endsWith(strSubstring)) {
            return false;
        }
        int length = str.length() - strSubstring.length();
        return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            return b(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }
}
