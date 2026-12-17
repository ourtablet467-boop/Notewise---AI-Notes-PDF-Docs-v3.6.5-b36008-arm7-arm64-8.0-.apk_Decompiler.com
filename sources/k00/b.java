package k00;

import com.huawei.hms.network.embedded.o9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l60.k f25381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l60.k f25382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l60.k f25383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l60.k f25384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l60.k f25385h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l60.k f25386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l60.k f25387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25388c;

    static {
        l60.k kVar = l60.k.f27200e;
        f25381d = p6.e.p(o9.f13172e);
        f25382e = p6.e.p(o9.f13173f);
        f25383f = p6.e.p(o9.f13174g);
        f25384g = p6.e.p(o9.f13175h);
        f25385h = p6.e.p(o9.f13176i);
        p6.e.p(":host");
        p6.e.p(":version");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(String str, String str2) {
        this(p6.e.p(str), p6.e.p(str2));
        l60.k kVar = l60.k.f27200e;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f25386a.equals(bVar.f25386a) && this.f25387b.equals(bVar.f25387b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f25387b.hashCode() + ((this.f25386a.hashCode() + 527) * 31);
    }

    public final String toString() {
        return xt.c.d(this.f25386a.t(), ": ", this.f25387b.t());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(l60.k kVar, String str) {
        this(kVar, p6.e.p(str));
        l60.k kVar2 = l60.k.f27200e;
    }

    public b(l60.k kVar, l60.k kVar2) {
        this.f25386a = kVar;
        this.f25387b = kVar2;
        this.f25388c = kVar2.d() + kVar.d() + 32;
    }
}
