package p4;

import java.util.regex.Pattern;
import n2.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f34202c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f34203d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f34204a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f34205b = new StringBuilder();

    public static String a(r rVar, StringBuilder sb2) {
        boolean z5 = false;
        sb2.setLength(0);
        int i11 = rVar.f29711b;
        int i12 = rVar.f29712c;
        while (i11 < i12 && !z5) {
            char c8 = (char) rVar.f29710a[i11];
            if (c8 < 'A' || c8 > 'Z') {
                if (c8 < 'a' || c8 > 'z') {
                    if (c8 < '0' || c8 > '9') {
                        if (c8 != '#' && c8 != '-' && c8 != '.') {
                            if (c8 == '_') {
                                i11++;
                                sb2.append(c8);
                            } else {
                                z5 = true;
                            }
                        }
                    }
                }
            }
            i11++;
            sb2.append(c8);
        }
        rVar.N(i11 - rVar.f29711b);
        return sb2.toString();
    }

    public static String b(r rVar, StringBuilder sb2) {
        c(rVar);
        if (rVar.a() == 0) {
            return null;
        }
        String strA = a(rVar, sb2);
        if (!strA.isEmpty()) {
            return strA;
        }
        return "" + ((char) rVar.z());
    }

    public static void c(r rVar) {
        loop0: while (true) {
            boolean z5 = true;
            while (true) {
                if (rVar.a() <= 0 || !z5) {
                    break loop0;
                }
                int i11 = rVar.f29711b;
                byte[] bArr = rVar.f29710a;
                byte b11 = bArr[i11];
                char c8 = (char) b11;
                if (c8 == '\t' || c8 == '\n' || c8 == '\f' || c8 == '\r' || c8 == ' ') {
                    rVar.N(1);
                    break;
                }
                int i12 = rVar.f29712c;
                int i13 = i11 + 2;
                if (i13 <= i12) {
                    int i14 = i11 + 1;
                    if (b11 == 47 && bArr[i14] == 42) {
                        while (true) {
                            int i15 = i13 + 1;
                            if (i15 >= i12) {
                                break;
                            }
                            if (((char) bArr[i13]) == '*' && ((char) bArr[i15]) == '/') {
                                i13 += 2;
                                i12 = i13;
                            } else {
                                i13 = i15;
                            }
                        }
                        rVar.N(i12 - rVar.f29711b);
                        break;
                    }
                }
                z5 = false;
            }
        }
    }
}
