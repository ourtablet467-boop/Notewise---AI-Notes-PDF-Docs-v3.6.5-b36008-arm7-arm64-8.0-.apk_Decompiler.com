package j5;

import kotlin.jvm.internal.IntCompanionObject;
import na.db;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l implements q50.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24769b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f24770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f24771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o40.c f24772e;

    public l(q50.i iVar, h5.a0 a0Var, p6.g gVar) {
        this.f24770c = iVar;
        this.f24771d = a0Var;
        this.f24772e = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // q50.i
    public final Object c(Object obj, t40.c cVar) {
        k kVar;
        q50.i iVar;
        switch (this.f24769b) {
            case 0:
                if (cVar instanceof k) {
                    kVar = (k) cVar;
                    int i11 = kVar.f24766c;
                    if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                        kVar.f24766c = i11 - IntCompanionObject.MIN_VALUE;
                    } else {
                        kVar = new k(this, cVar);
                    }
                } else {
                    kVar = new k(this, cVar);
                }
                Object obj2 = kVar.f24765b;
                u40.a aVar = u40.a.f40975b;
                int i12 = kVar.f24766c;
                if (i12 != 0) {
                    if (i12 == 1) {
                        iVar = kVar.f24767d;
                        sc.b(obj2);
                    } else {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        sc.b(obj2);
                    }
                }
                sc.b(obj2);
                q50.i iVar2 = (q50.i) this.f24770c;
                h5.a0 a0Var = (h5.a0) this.f24771d;
                p6.g gVar = (p6.g) this.f24772e;
                kVar.f24767d = iVar2;
                kVar.f24766c = 1;
                Object objD = db.d(a0Var, true, false, gVar, kVar);
                if (objD == aVar) {
                    return aVar;
                }
                obj2 = objD;
                iVar = iVar2;
                kVar.f24767d = null;
                kVar.f24766c = 2;
                return iVar.c(obj2, kVar) == aVar ? aVar : o40.w.f31517a;
            default:
                Object objA = r50.b.a((t40.i) this.f24770c, obj, this.f24771d, (c5.c) this.f24772e, cVar);
                return objA == u40.a.f40975b ? objA : o40.w.f31517a;
        }
    }

    public l(q50.i iVar, t40.i iVar2) {
        this.f24770c = iVar2;
        this.f24771d = s50.f.j(iVar2);
        this.f24772e = new c5.c(iVar, (t40.c) null, 23);
    }
}
