package n50;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends h1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f29784i = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f29785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p0 f29786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f29787h;

    public c(e eVar, n nVar) {
        this.f29787h = eVar;
        this.f29785f = nVar;
    }

    @Override // n50.h1
    public final boolean i() {
        return false;
    }

    @Override // n50.h1
    public final void j(Throwable th2) {
        n nVar = this.f29785f;
        if (th2 != null) {
            nVar.getClass();
            g60.v vVarF = nVar.F(new w(th2, false), null);
            if (vVarF != null) {
                nVar.h(vVarF);
                d dVar = (d) f29784i.get(this);
                if (dVar != null) {
                    dVar.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e.f29798b;
        e eVar = this.f29787h;
        if (atomicIntegerFieldUpdater.decrementAndGet(eVar) == 0) {
            h0[] h0VarArr = eVar.f29799a;
            ArrayList arrayList = new ArrayList(h0VarArr.length);
            for (h0 h0Var : h0VarArr) {
                arrayList.add(h0Var.getCompleted());
            }
            nVar.resumeWith(arrayList);
        }
    }
}
