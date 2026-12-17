package j20;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24477d;

    public b(int i11, int i12, int i13, String str) {
        this.f24474a = i11;
        this.f24475b = i12;
        this.f24476c = i13;
        this.f24477d = str;
    }

    public static b a(int i11, int i12, String str) {
        return new b(i11, i12, c.b(i11 << 3), str);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f24474a == bVar.f24474a && this.f24475b == bVar.f24475b && this.f24476c == bVar.f24476c && this.f24477d.equals(bVar.f24477d);
    }

    public final int hashCode() {
        return ((((((this.f24474a ^ 1000003) * 1000003) ^ this.f24475b) * 1000003) ^ this.f24476c) * 1000003) ^ this.f24477d.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProtoFieldInfo{fieldNumber=");
        sb2.append(this.f24474a);
        sb2.append(", tag=");
        sb2.append(this.f24475b);
        sb2.append(", tagSize=");
        sb2.append(this.f24476c);
        sb2.append(", jsonName=");
        return a2.b.k(sb2, this.f24477d, "}");
    }
}
