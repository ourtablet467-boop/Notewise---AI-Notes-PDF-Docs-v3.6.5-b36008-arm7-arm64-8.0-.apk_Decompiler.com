package g10;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b10.d f19837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f19840d;

    public d(b10.d dVar, String str) {
        this.f19837a = dVar;
        this.f19838b = str;
        this.f19839c = ((dVar.hashCode() ^ 1000003) * 1000003) ^ str.hashCode();
    }

    public static d a(b10.d dVar, String str) {
        if (str == null) {
            str = "";
        }
        return new d(dVar, str);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f19837a.equals(dVar.f19837a) && this.f19838b.equals(dVar.f19838b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f19839c;
    }

    public final String toString() {
        return this.f19838b;
    }
}
