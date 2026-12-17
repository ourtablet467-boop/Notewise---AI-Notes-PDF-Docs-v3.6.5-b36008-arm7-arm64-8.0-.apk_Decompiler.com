package o4;

import android.graphics.Rect;
import h4.f;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f31472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f31473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f31474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f31475i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f31468b = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f31469c = -9223372036854775807L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f31467a = new int[4];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f31476j = -1;
    public int k = -1;

    public static int a(int i11, int[] iArr) {
        return (i11 < 0 || i11 >= iArr.length) ? iArr[0] : iArr[i11];
    }

    public static int c(int i11, int i12) {
        return (i11 & 16777215) | ((i12 * 17) << 24);
    }

    public final void b(f fVar, boolean z5, Rect rect, int[] iArr) {
        int i11;
        int i12;
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i13 = !z5 ? 1 : 0;
        int i14 = i13 * iWidth;
        while (true) {
            int i15 = 0;
            do {
                int i16 = 1;
                int iG = 0;
                while (true) {
                    if (iG >= i16 || i16 > 64) {
                        i11 = iG & 3;
                        if (iG >= 4) {
                            i12 = iG >> 2;
                            break;
                        } else {
                            i12 = iWidth;
                            break;
                        }
                    }
                    if (fVar.b() < 4) {
                        i11 = -1;
                        i12 = 0;
                        break;
                    } else {
                        iG = (iG << 4) | fVar.g(4);
                        i16 <<= 2;
                    }
                }
                int iMin = Math.min(i12, iWidth - i15);
                if (iMin > 0) {
                    int i17 = i14 + iMin;
                    Arrays.fill(iArr, i14, i17, this.f31467a[i11]);
                    i15 += iMin;
                    i14 = i17;
                }
            } while (i15 < iWidth);
            i13 += 2;
            if (i13 >= iHeight) {
                return;
            }
            i14 = i13 * iWidth;
            fVar.c();
        }
    }
}
