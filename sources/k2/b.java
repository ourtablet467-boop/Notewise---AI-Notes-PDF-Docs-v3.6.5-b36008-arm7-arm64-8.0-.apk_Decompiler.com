package k2;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri[] f25446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0[] f25447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f25448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f25449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f25450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c[] f25451h;

    static {
        a.b0(0, 1, 2, 3, 4);
        a.b0(5, 6, 7, 8, 9);
        n2.d0.F(10);
        n2.d0.F(11);
    }

    public b(int i11, int i12, int[] iArr, c0[] c0VarArr, long[] jArr, String[] strArr, c[] cVarArr) {
        Uri uri;
        int i13 = 0;
        boolean z5 = true;
        tc.b.e(iArr.length == c0VarArr.length);
        if (iArr.length != cVarArr.length) {
            z5 = false;
        }
        tc.b.e(z5);
        this.f25444a = i11;
        this.f25445b = i12;
        this.f25448e = iArr;
        this.f25447d = c0VarArr;
        this.f25449f = jArr;
        this.f25446c = new Uri[c0VarArr.length];
        while (true) {
            Uri[] uriArr = this.f25446c;
            if (i13 >= uriArr.length) {
                this.f25450g = strArr;
                this.f25451h = cVarArr;
                return;
            }
            c0 c0Var = c0VarArr[i13];
            if (c0Var == null) {
                uri = null;
            } else {
                z zVar = c0Var.f25454b;
                zVar.getClass();
                uri = zVar.f25712a;
            }
            uriArr[i13] = uri;
            i13++;
        }
    }

    public final int a(int i11) {
        int i12;
        int i13 = i11 + 1;
        while (true) {
            int[] iArr = this.f25448e;
            if (i13 >= iArr.length || (i12 = iArr[i13]) == 0) {
                break;
            }
            if (i12 != 1) {
                i13++;
            }
            return i13;
        }
        return i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f25444a == bVar.f25444a && this.f25445b == bVar.f25445b && Arrays.equals(this.f25447d, bVar.f25447d) && Arrays.equals(this.f25448e, bVar.f25448e) && Arrays.equals(this.f25449f, bVar.f25449f) && Arrays.equals(this.f25450g, bVar.f25450g) && Arrays.equals(this.f25451h, bVar.f25451h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = ((this.f25444a * 31) + this.f25445b) * 31;
        int i12 = (int) 0;
        return (Arrays.hashCode(this.f25451h) + ((((((Arrays.hashCode(this.f25449f) + ((Arrays.hashCode(this.f25448e) + ((Arrays.hashCode(this.f25447d) + ((i11 + i12) * 31)) * 31)) * 31)) * 31) + i12) * 961) + Arrays.hashCode(this.f25450g)) * 31)) * 31;
    }
}
