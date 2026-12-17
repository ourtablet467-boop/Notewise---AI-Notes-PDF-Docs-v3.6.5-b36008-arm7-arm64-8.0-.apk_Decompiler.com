package na;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class le {
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public static final Object a(p50.q qVar, Function0 function0, v40.c cVar) {
        p50.o frame;
        if (cVar instanceof p50.o) {
            frame = (p50.o) cVar;
            int i11 = frame.f34334d;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                frame.f34334d = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                frame = new p50.o(cVar);
            }
        } else {
            frame = new p50.o(cVar);
        }
        Object obj = frame.f34333c;
        u40.a aVar = u40.a.f40975b;
        int i12 = frame.f34334d;
        try {
            if (i12 == 0) {
                sc.b(obj);
                if (frame.getContext().get(n50.a0.f29774c) != qVar) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                frame.f34332b = function0;
                frame.f34334d = 1;
                n50.n nVar = new n50.n(1, oa.w0.b(frame));
                nVar.s();
                ((p50.p) qVar).Z(new h5.b(nVar, 1));
                Object objR = nVar.r();
                if (objR == aVar) {
                    Intrinsics.checkNotNullParameter(frame, "frame");
                }
                if (objR == aVar) {
                    return aVar;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function0 = frame.f34332b;
                sc.b(obj);
            }
            function0.invoke();
            return o40.w.f31517a;
        } catch (Throwable th2) {
            function0.invoke();
            throw th2;
        }
    }
}
