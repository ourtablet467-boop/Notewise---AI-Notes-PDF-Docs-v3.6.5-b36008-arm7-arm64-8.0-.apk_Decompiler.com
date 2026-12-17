package q50;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f36529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f36530c;

    public f(g gVar, Ref.ObjectRef objectRef, i iVar) {
        this.f36529b = objectRef;
        this.f36530c = iVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // q50.i
    public final Object c(Object obj, t40.c cVar) {
        e eVar;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i11 = eVar.f36528d;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                eVar.f36528d = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object obj2 = eVar.f36526b;
        u40.a aVar = u40.a.f40975b;
        int i12 = eVar.f36528d;
        o40.w wVar = o40.w.f31517a;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sc.b(obj2);
            return wVar;
        }
        sc.b(obj2);
        Ref.ObjectRef objectRef = this.f36529b;
        T t10 = objectRef.element;
        if (t10 == r50.b.f37719b || !Intrinsics.areEqual(t10, obj)) {
            objectRef.element = obj;
            eVar.f36528d = 1;
            if (this.f36530c.c(obj, eVar) == aVar) {
                return aVar;
            }
        }
        return wVar;
    }
}
