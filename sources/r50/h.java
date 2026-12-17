package r50;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import n50.c0;
import n50.d0;
import n50.e0;
import n50.f1;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements q50.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f37730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f37731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f37732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q50.i f37733e;

    public h(Ref.ObjectRef objectRef, c0 c0Var, j jVar, q50.i iVar) {
        this.f37730b = objectRef;
        this.f37731c = c0Var;
        this.f37732d = jVar;
        this.f37733e = iVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v7, types: [T, n50.x1] */
    @Override // q50.i
    public final Object c(Object obj, t40.c cVar) {
        g gVar;
        h hVar;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i11 = gVar.f37729f;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                gVar.f37729f = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object obj2 = gVar.f37727d;
        u40.a aVar = u40.a.f40975b;
        int i12 = gVar.f37729f;
        if (i12 == 0) {
            sc.b(obj2);
            f1 f1Var = (f1) this.f37730b.element;
            if (f1Var != null) {
                f1Var.cancel(new ChildCancelledException());
                gVar.f37725b = this;
                gVar.f37726c = obj;
                gVar.f37729f = 1;
                if (f1Var.join(gVar) == aVar) {
                    return aVar;
                }
            }
            hVar = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = gVar.f37726c;
            hVar = gVar.f37725b;
            sc.b(obj2);
        }
        Object obj3 = obj;
        hVar.f37730b.element = e0.u(hVar.f37731c, null, d0.f29795e, new c5.b(hVar.f37732d, hVar.f37733e, obj3, null, 14), 1);
        return o40.w.f31517a;
    }
}
