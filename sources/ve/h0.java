package ve;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43178c;

    public h0(String str, int i11, int i12) {
        this.f43176a = str;
        this.f43177b = i11;
        this.f43178c = i12;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f43177b == h0Var.f43177b && this.f43178c == h0Var.f43178c && Objects.equals(this.f43176a, h0Var.f43176a);
    }

    public final int hashCode() {
        return Objects.hash(this.f43176a, Integer.valueOf(this.f43177b), Integer.valueOf(this.f43178c));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DocumentTypeBackfiller.BackfillKey(path=");
        sb2.append(this.f43176a);
        sb2.append(", readTimeSeconds=");
        sb2.append(this.f43177b);
        sb2.append(", readTimeNanos=");
        return a2.b.g(this.f43178c, ")", sb2);
    }
}
