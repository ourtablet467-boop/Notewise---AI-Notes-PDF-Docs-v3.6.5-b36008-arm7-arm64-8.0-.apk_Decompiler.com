package q50;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Ref;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f36605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f36606c;

    public t(i iVar, Ref.ObjectRef objectRef) {
        this.f36605b = iVar;
        this.f36606c = objectRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Throwable] */
    @Override // q50.i
    public final Object c(Object obj, t40.c cVar) {
        s sVar;
        t tVar;
        if (cVar instanceof s) {
            sVar = (s) cVar;
            int i11 = sVar.f36604e;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                sVar.f36604e = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                sVar = new s(this, cVar);
            }
        } else {
            sVar = new s(this, cVar);
        }
        Object obj2 = sVar.f36602c;
        u40.a aVar = u40.a.f40975b;
        int i12 = sVar.f36604e;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar = sVar.f36601b;
            try {
                sc.b(obj2);
                return o40.w.f31517a;
            } catch (Throwable th2) {
                th = th2;
                tVar.f36606c.element = th;
                throw th;
            }
        }
        sc.b(obj2);
        try {
            i iVar = this.f36605b;
            sVar.f36601b = this;
            sVar.f36604e = 1;
            if (iVar.c(obj, sVar) == aVar) {
                return aVar;
            }
            return o40.w.f31517a;
        } catch (Throwable th3) {
            th = th3;
            tVar = this;
            tVar.f36606c.element = th;
            throw th;
        }
    }
}
