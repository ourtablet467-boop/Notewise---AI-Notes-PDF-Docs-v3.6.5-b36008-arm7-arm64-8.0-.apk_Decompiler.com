package hh;

import java.util.Arrays;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f22227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f22228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f22230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f22231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f22232g;

    static {
        new b(new a());
    }

    public /* synthetic */ b(a aVar) {
        this.f22226a = aVar.f22219a;
        this.f22227b = aVar.f22220b;
        this.f22228c = aVar.f22221c;
        this.f22229d = aVar.f22222d;
        this.f22230e = aVar.f22223e;
        this.f22231f = aVar.f22224f;
        aVar.f22225g.isPresent();
        this.f22232g = true;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (!e0.k(null, null) || this.f22226a != bVar.f22226a || !Arrays.equals(this.f22227b, bVar.f22227b) || !e0.k(null, null) || this.f22228c != bVar.f22228c || this.f22229d != bVar.f22229d || this.f22230e != bVar.f22230e || this.f22231f != bVar.f22231f || this.f22232g != bVar.f22232g) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Arrays.hashCode(new Object[]{null, 1, bool, bool, bool, Integer.valueOf(this.f22226a), Integer.valueOf(Arrays.hashCode(this.f22227b)), null, "", Boolean.valueOf(this.f22228c), Boolean.valueOf(this.f22229d), Boolean.valueOf(this.f22230e), Boolean.valueOf(this.f22231f), Boolean.FALSE, Boolean.valueOf(this.f22232g)});
    }
}
