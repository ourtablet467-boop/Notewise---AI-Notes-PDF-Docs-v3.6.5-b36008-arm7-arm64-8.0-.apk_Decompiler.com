package sd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f39284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f39285b;

    public q(Class cls, Class cls2) {
        this.f39284a = cls;
        this.f39285b = cls2;
    }

    public static q a(Class cls) {
        return new q(p.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f39285b.equals(qVar.f39285b)) {
            return this.f39284a.equals(qVar.f39284a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f39284a.hashCode() + (this.f39285b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f39285b;
        Class cls2 = this.f39284a;
        if (cls2 == p.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
