package v2;

import java.util.ArrayList;
import java.util.List;
import k2.t;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends m implements u2.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f42104i;

    public k(t tVar, f1 f1Var, n nVar, ArrayList arrayList, List list, List list2) {
        super(tVar, f1Var, nVar, arrayList, list, list2);
        this.f42104i = nVar;
    }

    @Override // u2.g
    public final boolean C() {
        return this.f42104i.i();
    }

    @Override // u2.g
    public final long F() {
        return this.f42104i.f42114d;
    }

    @Override // u2.g
    public final long G(long j11) {
        return this.f42104i.d(j11);
    }

    @Override // u2.g
    public final long J(long j11, long j12) {
        return this.f42104i.b(j11, j12);
    }

    @Override // u2.g
    public final long a(long j11) {
        return this.f42104i.g(j11);
    }

    @Override // u2.g
    public final long b(long j11, long j12) {
        return this.f42104i.e(j11, j12);
    }

    @Override // v2.m
    public final String c() {
        return null;
    }

    @Override // v2.m
    public final u2.g d() {
        return this;
    }

    @Override // v2.m
    public final j e() {
        return null;
    }

    @Override // u2.g
    public final long f(long j11, long j12) {
        return this.f42104i.c(j11, j12);
    }

    @Override // u2.g
    public final long i(long j11, long j12) {
        n nVar = this.f42104i;
        if (nVar.f42116f != null) {
            return -9223372036854775807L;
        }
        long jB = nVar.b(j11, j12) + nVar.c(j11, j12);
        return (nVar.e(jB, j11) + nVar.g(jB)) - nVar.f42119i;
    }

    @Override // u2.g
    public final j j(long j11) {
        return this.f42104i.h(this, j11);
    }

    @Override // u2.g
    public final long r(long j11, long j12) {
        return this.f42104i.f(j11, j12);
    }
}
