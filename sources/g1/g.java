package g1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import na.qc;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    /* JADX WARN: Code duplicated, block: B:28:0x00a0 A[LOOP:0: B:29:0x00a1->B:28:0x00a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, java.lang.Throwable] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00cd -> B:29:0x00a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00d2 -> B:29:0x00a1). Please report as a decompilation issue!!! */
    public static final Object a(List list, p0 p0Var, v40.c cVar) throws Throwable {
        d dVar;
        List list2;
        Ref.ObjectRef objectRef;
        Iterator it;
        Throwable th2;
        d50.a aVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i11 = dVar.f19624e;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                dVar.f19624e = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                dVar = new d(cVar);
            }
        } else {
            dVar = new d(cVar);
        }
        Object obj = dVar.f19623d;
        u40.a aVar2 = u40.a.f40975b;
        int i12 = dVar.f19624e;
        if (i12 != 0) {
            if (i12 == 1) {
                list2 = (List) dVar.f19621b;
                sc.b(obj);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = dVar.f19622c;
                objectRef = (Ref.ObjectRef) dVar.f19621b;
                try {
                    sc.b(obj);
                } catch (Throwable th3) {
                    T t10 = objectRef.element;
                    if (t10 == 0) {
                        objectRef.element = th3;
                    } else {
                        Intrinsics.checkNotNull(t10);
                        qc.a((Throwable) t10, th3);
                    }
                }
            }
            while (it.hasNext()) {
                aVar = (d50.a) it.next();
                dVar.f19621b = objectRef;
                dVar.f19622c = it;
                dVar.f19624e = 2;
                if (aVar.invoke(dVar) == aVar2) {
                    return aVar2;
                }
            }
            th2 = (Throwable) objectRef.element;
            if (th2 == null) {
                return o40.w.f31517a;
            }
            throw th2;
        }
        sc.b(obj);
        ArrayList arrayList = new ArrayList();
        f fVar = new f(list, arrayList, null);
        dVar.f19621b = arrayList;
        dVar.f19624e = 1;
        if (((m) p0Var).a(fVar, dVar) == aVar2) {
            return aVar2;
        }
        list2 = arrayList;
        objectRef = new Ref.ObjectRef();
        it = list2.iterator();
        while (it.hasNext()) {
            aVar = (d50.a) it.next();
            dVar.f19621b = objectRef;
            dVar.f19622c = it;
            dVar.f19624e = 2;
            if (aVar.invoke(dVar) == aVar2) {
                return aVar2;
            }
        }
        th2 = (Throwable) objectRef.element;
        if (th2 == null) {
            return o40.w.f31517a;
        }
        throw th2;
    }
}
