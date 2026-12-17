package q50;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Ref;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.BooleanRef f36619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f36620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.q f36621d;

    public w(Ref.BooleanRef booleanRef, i iVar, androidx.lifecycle.q qVar) {
        this.f36619b = booleanRef;
        this.f36620c = iVar;
        this.f36621d = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // q50.i
    public final Object c(Object obj, t40.c cVar) throws Throwable {
        v vVar;
        w wVar;
        if (cVar instanceof v) {
            vVar = (v) cVar;
            int i11 = vVar.f36618f;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                vVar.f36618f = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                vVar = new v(this, cVar);
            }
        } else {
            vVar = new v(this, cVar);
        }
        Object objInvoke = vVar.f36616d;
        u40.a aVar = u40.a.f40975b;
        int i12 = vVar.f36618f;
        o40.w wVar2 = o40.w.f31517a;
        if (i12 == 0) {
            sc.b(objInvoke);
            if (this.f36619b.element) {
                vVar.f36618f = 1;
                if (this.f36620c.c(obj, vVar) != aVar) {
                    return wVar2;
                }
            } else {
                vVar.f36614b = this;
                vVar.f36615c = obj;
                vVar.f36618f = 2;
                objInvoke = this.f36621d.invoke(obj, vVar);
                if (objInvoke != aVar) {
                    wVar = this;
                }
            }
            return aVar;
        }
        if (i12 == 1) {
            sc.b(objInvoke);
            return wVar2;
        }
        if (i12 != 2) {
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sc.b(objInvoke);
            return wVar2;
        }
        obj = vVar.f36615c;
        wVar = vVar.f36614b;
        sc.b(objInvoke);
        if (!((Boolean) objInvoke).booleanValue()) {
            wVar.f36619b.element = true;
            i iVar = wVar.f36620c;
            vVar.f36614b = null;
            vVar.f36615c = null;
            vVar.f36618f = 3;
            if (iVar.c(obj, vVar) == aVar) {
                return aVar;
            }
        }
        return wVar2;
    }
}
