package en;

import df.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ay.a f18149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18150b;

    public a(ay.a aVar, boolean z5) {
        this.f18149a = aVar;
        this.f18150b = z5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f18149a.equals(aVar.f18149a) && this.f18150b == aVar.f18150b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f18149a.hashCode() ^ 1000003) * 1000003) ^ (this.f18150b ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LanguageItemViewHolderData{locale=");
        sb2.append(this.f18149a);
        sb2.append(", isSelected=");
        return f.n(sb2, this.f18150b, "}");
    }
}
