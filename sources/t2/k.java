package t2;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f39634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f39635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f39636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k2.g f39637g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f39638h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f39639i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f39640j;
    public final boolean k;

    public k(j jVar) {
        this.f39631a = jVar.f39608a;
        this.f39632b = jVar.f39609b;
        this.f39633c = jVar.f39610c;
        this.f39634d = jVar.f39611d;
        this.f39635e = jVar.f39612e;
        this.f39636f = jVar.f39613f;
        this.f39637g = jVar.f39614g;
        this.f39638h = jVar.f39615h;
        this.f39639i = jVar.f39616i;
        this.f39640j = jVar.f39617j;
        this.k = jVar.k;
    }

    public final j a() {
        j jVar = new j();
        jVar.f39608a = this.f39631a;
        jVar.f39609b = this.f39632b;
        jVar.f39610c = this.f39633c;
        jVar.f39611d = this.f39634d;
        jVar.f39612e = this.f39635e;
        jVar.f39613f = this.f39636f;
        jVar.f39614g = this.f39637g;
        jVar.f39615h = this.f39638h;
        jVar.f39616i = this.f39639i;
        jVar.f39617j = this.f39640j;
        jVar.k = this.k;
        return jVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && k.class == obj.getClass()) {
                k kVar = (k) obj;
                if (this.f39631a == kVar.f39631a && this.f39632b == kVar.f39632b && this.f39633c == kVar.f39633c && this.f39634d == kVar.f39634d && this.f39635e == kVar.f39635e && this.f39636f == kVar.f39636f && this.f39638h == kVar.f39638h && this.f39639i == kVar.f39639i && this.f39640j == kVar.f39640j && this.k == kVar.k && this.f39637g.equals(kVar.f39637g)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f39631a), Integer.valueOf(this.f39632b), Integer.valueOf(this.f39633c), Boolean.valueOf(this.f39634d), Boolean.valueOf(this.f39635e), Integer.valueOf(this.f39636f), this.f39637g, Integer.valueOf(this.f39638h), Integer.valueOf(this.f39639i), Boolean.valueOf(this.k), Boolean.valueOf(this.f39640j));
    }
}
