package n50;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class g1 extends q1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29825d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(f1 f1Var) {
        q1 q1VarH;
        super(true);
        boolean z5 = true;
        D(f1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = q1.f29870c;
        q qVar = (q) atomicReferenceFieldUpdater.get(this);
        r rVar = qVar instanceof r ? (r) qVar : null;
        if (rVar == null || (q1VarH = rVar.h()) == null) {
            z5 = false;
            break;
        }
        while (!q1VarH.x()) {
            q qVar2 = (q) atomicReferenceFieldUpdater.get(q1VarH);
            r rVar2 = qVar2 instanceof r ? (r) qVar2 : null;
            if (rVar2 == null || (q1VarH = rVar2.h()) == null) {
                z5 = false;
                break;
            }
        }
        this.f29825d = z5;
    }

    @Override // n50.q1
    public final boolean x() {
        return this.f29825d;
    }

    @Override // n50.q1
    public final boolean y() {
        return true;
    }
}
