package xq;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f45324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f45325b;

    public a(boolean z5, boolean z11) {
        this.f45324a = z5;
        this.f45325b = z11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f45324a == aVar.f45324a && this.f45325b == aVar.f45325b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = 1237;
        int i12 = ((this.f45324a ? 1231 : 1237) ^ 1000003) * 1000003;
        if (this.f45325b) {
            i11 = 1231;
        }
        return i12 ^ i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UpdateAllPagesResult{pageListChanged=");
        sb2.append(this.f45324a);
        sb2.append(", pageAppearanceChanged=");
        return df.f.n(sb2, this.f45325b, "}");
    }
}
