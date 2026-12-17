package sw;

import df.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uq.a f39437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f39438b;

    public a(uq.a aVar, boolean z5) {
        this.f39437a = aVar;
        this.f39438b = z5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f39437a.equals(aVar.f39437a) && this.f39438b == aVar.f39438b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f39437a.hashCode() ^ 1000003) * 1000003) ^ (this.f39438b ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OcrLanguageItemViewHolderData{language=");
        sb2.append(this.f39437a);
        sb2.append(", isSelected=");
        return f.n(sb2, this.f39438b, "}");
    }
}
