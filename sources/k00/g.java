package k00;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f25411a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f25412b = new String[64];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f25413c = new String[256];

    static {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            String[] strArr = f25413c;
            if (i12 >= strArr.length) {
                break;
            }
            strArr[i12] = String.format("%8s", Integer.toBinaryString(i12)).replace(' ', '0');
            i12++;
        }
        String[] strArr2 = f25412b;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i13 = iArr[0];
        strArr2[i13 | 8] = a2.b.k(new StringBuilder(), strArr2[i13], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i14 = 0; i14 < 3; i14++) {
            int i15 = iArr2[i14];
            int i16 = iArr[0];
            String[] strArr3 = f25412b;
            int i17 = i16 | i15;
            strArr3[i17] = strArr3[i16] + '|' + strArr3[i15];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr3[i16]);
            sb2.append('|');
            strArr3[i17 | 8] = a2.b.k(sb2, strArr3[i15], "|PADDED");
        }
        while (true) {
            String[] strArr4 = f25412b;
            if (i11 >= strArr4.length) {
                return;
            }
            if (strArr4[i11] == null) {
                strArr4[i11] = f25413c[i11];
            }
            i11++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    public static String a(boolean z5, int i11, int i12, byte b11, byte b12) {
        String strReplace;
        String str = b11 < 10 ? f25411a[b11] : String.format("0x%02x", Byte.valueOf(b11));
        if (b12 == 0) {
            strReplace = "";
        } else {
            String[] strArr = f25413c;
            if (b11 == 2 || b11 == 3) {
                strReplace = strArr[b12];
            } else if (b11 == 4 || b11 == 6) {
                strReplace = b12 == 1 ? "ACK" : strArr[b12];
            } else if (b11 == 7 || b11 == 8) {
                strReplace = strArr[b12];
            } else {
                String str2 = b12 < 64 ? f25412b[b12] : strArr[b12];
                if (b11 != 5 || (b12 & 4) == 0) {
                    strReplace = (b11 != 0 || (b12 & 32) == 0) ? str2 : str2.replace("PRIORITY", "COMPRESSED");
                } else {
                    strReplace = str2.replace("HEADERS", "PUSH_PROMISE");
                }
            }
        }
        return String.format(Locale.US, "%s 0x%08x %5d %-13s %s", z5 ? "<<" : ">>", Integer.valueOf(i11), Integer.valueOf(i12), str, strReplace);
    }
}
