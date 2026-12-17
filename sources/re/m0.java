package re;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f38131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f38132b;

    public m0(boolean z5, boolean z11) {
        this.f38131a = z5;
        this.f38132b = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return this.f38131a == m0Var.f38131a && this.f38132b == m0Var.f38132b;
    }

    public final int hashCode() {
        return ((this.f38131a ? 1 : 0) * 31) + (this.f38132b ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SnapshotMetadata{hasPendingWrites=");
        sb2.append(this.f38131a);
        sb2.append(", isFromCache=");
        return a2.b.l(sb2, this.f38132b, '}');
    }
}
