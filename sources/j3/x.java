package j3;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Serializable f24679g;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean a(int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        if ((i11 & (-2097152)) != -2097152 || (i12 = (i11 >>> 19) & 3) == 1 || (i13 = (i11 >>> 17) & 3) == 0 || (i14 = (i11 >>> 12) & 15) == 0 || i14 == 15 || (i15 = (i11 >>> 10) & 3) == 3) {
            return false;
        }
        this.f24673a = i12;
        this.f24679g = a.f24545s[3 - i13];
        int i16 = a.f24546t[i15];
        this.f24675c = i16;
        int i17 = 2;
        if (i12 == 2) {
            this.f24675c = i16 / 2;
        } else if (i12 == 0) {
            this.f24675c = i16 / 4;
        }
        int i18 = (i11 >>> 9) & 1;
        int i19 = 1152;
        if (i13 != 1) {
            if (i13 != 2) {
                if (i13 != 3) {
                    throw new IllegalArgumentException();
                }
                i19 = 384;
            }
        } else if (i12 != 3) {
            i19 = 576;
        }
        this.f24678f = i19;
        if (i13 == 3) {
            int i21 = i12 == 3 ? a.f24547u[i14 - 1] : a.f24548v[i14 - 1];
            this.f24677e = i21;
            this.f24674b = (((i21 * 12) / this.f24675c) + i18) * 4;
        } else {
            int i22 = 144;
            if (i12 == 3) {
                int i23 = i13 == 2 ? a.f24549w[i14 - 1] : a.f24550x[i14 - 1];
                this.f24677e = i23;
                this.f24674b = ((i23 * 144) / this.f24675c) + i18;
            } else {
                int i24 = a.f24551y[i14 - 1];
                this.f24677e = i24;
                if (i13 == 1) {
                    i22 = 72;
                }
                this.f24674b = ((i22 * i24) / this.f24675c) + i18;
            }
        }
        if (((i11 >> 6) & 3) == 3) {
            i17 = 1;
        }
        this.f24676d = i17;
        return true;
    }
}
