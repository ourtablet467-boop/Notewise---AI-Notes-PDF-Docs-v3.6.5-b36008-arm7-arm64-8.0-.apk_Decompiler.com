package i4;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f23007f;

    public /* synthetic */ b(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f23002a = i11;
        this.f23003b = i12;
        this.f23004c = i13;
        this.f23005d = i14;
        this.f23006e = i15;
        this.f23007f = i16;
    }

    public static b a(String str) {
        tc.b.e(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = -1;
        for (int i16 = 0; i16 < strArrSplit.length; i16++) {
            String strW = tc.b.w(strArrSplit[i16].trim());
            strW.getClass();
            switch (strW) {
                case "end":
                    i13 = i16;
                    break;
                case "text":
                    i15 = i16;
                    break;
                case "layer":
                    i11 = i16;
                    break;
                case "start":
                    i12 = i16;
                    break;
                case "style":
                    i14 = i16;
                    break;
            }
        }
        if (i12 == -1 || i13 == -1 || i15 == -1) {
            return null;
        }
        return new b(i11, i12, i13, i14, i15, strArrSplit.length);
    }
}
