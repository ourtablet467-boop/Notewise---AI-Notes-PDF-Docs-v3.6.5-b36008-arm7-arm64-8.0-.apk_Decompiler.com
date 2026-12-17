package we;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f44214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f44215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f44216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f44217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f44218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f44219f;

    public k(h hVar) {
        this.f44214a = hVar;
        this.f44217d = n.f44225c;
    }

    public static k g(h hVar) {
        n nVar = n.f44225c;
        return new k(hVar, 1, nVar, nVar, new l(), 3);
    }

    public static k h(h hVar, n nVar) {
        k kVar = new k(hVar);
        kVar.b(nVar);
        return kVar;
    }

    public final void a(n nVar, l lVar) {
        this.f44216c = nVar;
        this.f44215b = 2;
        this.f44218e = lVar;
        this.f44219f = 3;
    }

    public final void b(n nVar) {
        this.f44216c = nVar;
        this.f44215b = 3;
        this.f44218e = new l();
        this.f44219f = 3;
    }

    public final boolean c() {
        return z.d.b(this.f44219f, 1);
    }

    public final boolean d() {
        return z.d.b(this.f44215b, 2);
    }

    public final boolean e() {
        return !z.d.b(this.f44215b, 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (this.f44214a.equals(kVar.f44214a) && this.f44216c.equals(kVar.f44216c) && z.d.b(this.f44215b, kVar.f44215b) && z.d.b(this.f44219f, kVar.f44219f)) {
                return this.f44218e.equals(kVar.f44218e);
            }
        }
        return false;
    }

    public final k f() {
        return new k(this.f44214a, this.f44215b, this.f44216c, this.f44217d, new l(this.f44218e.c()), this.f44219f);
    }

    public final int hashCode() {
        return this.f44214a.f44207b.hashCode();
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("Document{key=");
        sb2.append(this.f44214a);
        sb2.append(", version=");
        sb2.append(this.f44216c);
        sb2.append(", readTime=");
        sb2.append(this.f44217d);
        sb2.append(", type=");
        int i11 = this.f44215b;
        if (i11 == 1) {
            str = "INVALID";
        } else if (i11 == 2) {
            str = "FOUND_DOCUMENT";
        } else if (i11 != 3) {
            str = i11 != 4 ? "null" : "UNKNOWN_DOCUMENT";
        } else {
            str = "NO_DOCUMENT";
        }
        sb2.append(str);
        sb2.append(", documentState=");
        int i12 = this.f44219f;
        if (i12 == 1) {
            str2 = "HAS_LOCAL_MUTATIONS";
        } else if (i12 != 2) {
            str2 = i12 != 3 ? "null" : "SYNCED";
        } else {
            str2 = "HAS_COMMITTED_MUTATIONS";
        }
        sb2.append(str2);
        sb2.append(", value=");
        sb2.append(this.f44218e);
        sb2.append('}');
        return sb2.toString();
    }

    public k(h hVar, int i11, n nVar, n nVar2, l lVar, int i12) {
        this.f44214a = hVar;
        this.f44216c = nVar;
        this.f44217d = nVar2;
        this.f44215b = i11;
        this.f44219f = i12;
        this.f44218e = lVar;
    }
}
