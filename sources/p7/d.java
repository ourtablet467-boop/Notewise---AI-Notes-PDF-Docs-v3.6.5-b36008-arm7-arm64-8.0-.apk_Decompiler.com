package p7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f34419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Class f34421c;

    public d(e eVar) {
        this.f34419a = eVar;
    }

    @Override // p7.h
    public final void a() {
        this.f34419a.v(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f34420b == dVar.f34420b && this.f34421c == dVar.f34421c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.f34420b * 31;
        Class cls = this.f34421c;
        return i11 + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.f34420b + "array=" + this.f34421c + '}';
    }
}
