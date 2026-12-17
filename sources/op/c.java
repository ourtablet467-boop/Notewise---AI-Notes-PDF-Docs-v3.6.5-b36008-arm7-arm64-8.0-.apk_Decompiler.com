package op;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f33441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33442b;

    public c(List list, String str) {
        this.f33441a = list;
        this.f33442b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f33441a.equals(cVar.f33441a) && this.f33442b.equals(cVar.f33442b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f33441a.hashCode() ^ 1000003) * 1000003) ^ this.f33442b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReceiveFileIntentData{uris=");
        sb2.append(this.f33441a);
        sb2.append(", mimeType=");
        return a2.b.k(sb2, this.f33442b, "}");
    }
}
