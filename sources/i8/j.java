package i8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class f23175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class f23176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Class f23177c;

    public j(Class cls, Class cls2, Class cls3) {
        this.f23175a = cls;
        this.f23176b = cls2;
        this.f23177c = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f23175a.equals(jVar.f23175a) && this.f23176b.equals(jVar.f23176b) && l.b(this.f23177c, jVar.f23177c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f23176b.hashCode() + (this.f23175a.hashCode() * 31)) * 31;
        Class cls = this.f23177c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f23175a + ", second=" + this.f23176b + '}';
    }
}
