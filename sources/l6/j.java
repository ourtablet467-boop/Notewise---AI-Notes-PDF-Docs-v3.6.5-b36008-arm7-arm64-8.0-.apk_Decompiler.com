package l6;

import kotlin.jvm.internal.Intrinsics;
import na.sc;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends v40.i implements d50.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ q50.i f27137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object[] f27138d;

    @Override // d50.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        j jVar = new j(3, (t40.c) obj3);
        jVar.f27137c = (q50.i) obj;
        jVar.f27138d = (Object[]) obj2;
        return jVar.invokeSuspend(w.f31517a);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        c cVar;
        c cVar2;
        u40.a aVar = u40.a.f40975b;
        int i11 = this.f27136b;
        if (i11 == 0) {
            sc.b(obj);
            q50.i iVar = this.f27137c;
            c[] cVarArr = (c[]) this.f27138d;
            int length = cVarArr.length;
            int i12 = 0;
            while (true) {
                cVar = a.f27119a;
                if (i12 >= length) {
                    cVar2 = null;
                    break;
                }
                cVar2 = cVarArr[i12];
                if (!Intrinsics.areEqual(cVar2, cVar)) {
                    break;
                }
                i12++;
            }
            if (cVar2 != null) {
                cVar = cVar2;
            }
            this.f27136b = 1;
            if (iVar.c(cVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sc.b(obj);
        }
        return w.f31517a;
    }
}
