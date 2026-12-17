package k2;

import com.huawei.hms.network.embedded.c4;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f25459c = new d(new b[0]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f25460d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b[] f25462b;

    static {
        b bVar = new b(-1, -1, new int[0], new c0[0], new long[0], new String[0], new c[0]);
        int[] iArr = bVar.f25448e;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = bVar.f25449f;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        c0[] c0VarArr = (c0[]) Arrays.copyOf(bVar.f25447d, 0);
        String[] strArr = (String[]) Arrays.copyOf(bVar.f25450g, 0);
        c[] cVarArr = bVar.f25451h;
        f25460d = new b(0, bVar.f25445b, iArrCopyOf, c0VarArr, jArrCopyOf, strArr, (c[]) Arrays.copyOf(cVarArr, Math.max(0, cVarArr.length)));
        n2.d0.F(1);
        n2.d0.F(2);
        n2.d0.F(3);
        n2.d0.F(4);
    }

    public d(b[] bVarArr) {
        this.f25461a = bVarArr.length;
        this.f25462b = bVarArr;
    }

    public final b a(int i11) {
        return i11 < 0 ? f25460d : this.f25462b[i11];
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f25461a == dVar.f25461a && Arrays.equals(this.f25462b, dVar.f25462b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f25462b) + (((((this.f25461a * 961) + ((int) 0)) * 31) + ((int) (-9223372036854775807L))) * 961);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i11 = 0;
        while (true) {
            b[] bVarArr = this.f25462b;
            if (i11 >= bVarArr.length) {
                sb2.append("])");
                return sb2.toString();
            }
            sb2.append("adGroup(timeUs=0, ads=[");
            bVarArr[i11].getClass();
            for (int i12 = 0; i12 < bVarArr[i11].f25448e.length; i12++) {
                sb2.append("ad(state=");
                int i13 = bVarArr[i11].f25448e[i12];
                if (i13 == 0) {
                    sb2.append('_');
                } else if (i13 == 1) {
                    sb2.append('R');
                } else if (i13 == 2) {
                    sb2.append('S');
                } else if (i13 == 3) {
                    sb2.append('P');
                } else if (i13 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(bVarArr[i11].f25449f[i12]);
                sb2.append(c4.f11940l);
                if (i12 < bVarArr[i11].f25448e.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i11 < bVarArr.length - 1) {
                sb2.append(", ");
            }
            i11++;
        }
    }
}
