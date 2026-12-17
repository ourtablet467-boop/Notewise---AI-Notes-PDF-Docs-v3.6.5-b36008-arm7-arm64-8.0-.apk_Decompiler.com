package r;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends e implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f37202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f37203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37204d;

    public b(c cVar, c cVar2, int i11) {
        this.f37204d = i11;
        this.f37202b = cVar2;
        this.f37203c = cVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // r.e
    public final void a(c cVar) {
        c cVar2;
        c cVarB = null;
        if (this.f37202b == cVar && cVar == this.f37203c) {
            this.f37203c = null;
            this.f37202b = null;
        }
        c cVar3 = this.f37202b;
        if (cVar3 == cVar) {
            switch (this.f37204d) {
                case 0:
                    cVar2 = cVar3.f37208e;
                    break;
                default:
                    cVar2 = cVar3.f37207d;
                    break;
            }
            this.f37202b = cVar2;
        }
        c cVar4 = this.f37203c;
        if (cVar4 == cVar) {
            c cVar5 = this.f37202b;
            if (cVar4 != cVar5 && cVar5 != null) {
                cVarB = b(cVar4);
            }
            this.f37203c = cVarB;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final c b(c cVar) {
        switch (this.f37204d) {
            case 0:
                return cVar.f37207d;
            default:
                return cVar.f37208e;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f37203c != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.f37203c;
        c cVar2 = this.f37202b;
        this.f37203c = (cVar == cVar2 || cVar2 == null) ? null : b(cVar);
        return cVar;
    }
}
