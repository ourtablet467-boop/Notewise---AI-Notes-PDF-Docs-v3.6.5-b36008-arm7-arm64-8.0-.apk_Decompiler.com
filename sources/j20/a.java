package j20;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24473b;

    public a(int i11, String str) {
        this.f24472a = i11;
        this.f24473b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f24472a == aVar.f24472a && this.f24473b.equals(aVar.f24473b);
    }

    public final int hashCode() {
        return ((this.f24472a ^ 1000003) * 1000003) ^ this.f24473b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProtoEnumInfo{enumNumber=");
        sb2.append(this.f24472a);
        sb2.append(", jsonName=");
        return a2.b.k(sb2, this.f24473b, "}");
    }
}
