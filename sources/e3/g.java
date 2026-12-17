package e3;

import k2.t;
import uc.n0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17643c;

    public g(t tVar, int i11) {
        boolean z5 = true;
        if ((tVar.f25625e & 1) == 0) {
            z5 = false;
        }
        this.f17642b = z5;
        this.f17643c = r2.a.n(i11, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g gVar = (g) obj;
        return n0.f41261a.d(this.f17643c, gVar.f17643c).d(this.f17642b, gVar.f17642b).f();
    }
}
