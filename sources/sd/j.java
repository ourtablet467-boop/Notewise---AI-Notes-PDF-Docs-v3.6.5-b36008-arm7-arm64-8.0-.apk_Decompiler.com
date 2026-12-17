package sd;

import na.hh;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f39266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39268c;

    public j(int i11, int i12, Class cls) {
        this(q.a(cls), i11, i12);
    }

    public static j a(Class cls) {
        return new j(0, 2, cls);
    }

    public static j b(Class cls) {
        return new j(0, 1, cls);
    }

    public static j c(Class cls) {
        return new j(1, 0, cls);
    }

    public static j d(q qVar) {
        return new j(qVar, 1, 0);
    }

    public static j e(Class cls) {
        return new j(1, 1, cls);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f39266a.equals(jVar.f39266a) && this.f39267b == jVar.f39267b && this.f39268c == jVar.f39268c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f39266a.hashCode() ^ 1000003) * 1000003) ^ this.f39267b) * 1000003) ^ this.f39268c;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f39266a);
        sb2.append(", type=");
        int i11 = this.f39267b;
        if (i11 == 1) {
            str = "required";
        } else {
            str = i11 == 0 ? "optional" : "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        int i12 = this.f39268c;
        if (i12 == 0) {
            str2 = jl.e.DIRECT_TAG;
        } else if (i12 == 1) {
            str2 = "provider";
        } else {
            if (i12 != 2) {
                throw new AssertionError(n2.q.g(i12, "Unsupported injection: "));
            }
            str2 = "deferred";
        }
        return a2.b.k(sb2, str2, "}");
    }

    public j(q qVar, int i11, int i12) {
        hh.a(qVar, "Null dependency anInterface.");
        this.f39266a = qVar;
        this.f39267b = i11;
        this.f39268c = i12;
    }
}
