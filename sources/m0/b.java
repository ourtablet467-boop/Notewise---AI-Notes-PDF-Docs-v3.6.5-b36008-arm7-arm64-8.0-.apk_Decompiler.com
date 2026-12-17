package m0;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f28189e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28193d;

    public b(int i11, int i12, int i13, int i14) {
        this.f28190a = i11;
        this.f28191b = i12;
        this.f28192c = i13;
        this.f28193d = i14;
    }

    public static b a(b bVar, b bVar2) {
        return b(Math.max(bVar.f28190a, bVar2.f28190a), Math.max(bVar.f28191b, bVar2.f28191b), Math.max(bVar.f28192c, bVar2.f28192c), Math.max(bVar.f28193d, bVar2.f28193d));
    }

    public static b b(int i11, int i12, int i13, int i14) {
        return (i11 == 0 && i12 == 0 && i13 == 0 && i14 == 0) ? f28189e : new b(i11, i12, i13, i14);
    }

    public static b c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return k2.e.n(this.f28190a, this.f28191b, this.f28192c, this.f28193d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f28193d == bVar.f28193d && this.f28190a == bVar.f28190a && this.f28192c == bVar.f28192c && this.f28191b == bVar.f28191b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f28190a * 31) + this.f28191b) * 31) + this.f28192c) * 31) + this.f28193d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f28190a);
        sb2.append(", top=");
        sb2.append(this.f28191b);
        sb2.append(", right=");
        sb2.append(this.f28192c);
        sb2.append(", bottom=");
        return k2.a.X(sb2, this.f28193d, '}');
    }
}
