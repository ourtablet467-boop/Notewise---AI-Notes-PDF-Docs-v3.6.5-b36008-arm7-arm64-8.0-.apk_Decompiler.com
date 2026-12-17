package df;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements ef.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f16893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f16894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f16895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f16896d;

    public d(j jVar, j jVar2, j jVar3, j jVar4) {
        this.f16893a = jVar;
        this.f16894b = jVar2;
        this.f16895c = jVar3;
        this.f16896d = jVar4;
    }

    @Override // n40.a
    public final Object get() {
        return new c((jf.b) this.f16893a.f16929b, (jf.b) this.f16894b.f16929b, (sd.o) this.f16895c.f16929b, (Executor) this.f16896d.f16929b);
    }
}
