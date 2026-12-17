package v0;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t0 extends v40.h implements d50.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f41904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f41905e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(View view, t40.c cVar) {
        super(2, cVar);
        this.f41905e = view;
    }

    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        t0 t0Var = new t0(this.f41905e, cVar);
        t0Var.f41904d = obj;
        return t0Var;
    }

    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        return ((t0) create((j50.j) obj, (t40.c) obj2)).invokeSuspend(o40.w.f31517a);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        u40.a aVar = u40.a.f40975b;
        int i11 = this.f41903c;
        View view = this.f41905e;
        if (i11 == 0) {
            sc.b(obj);
            j50.j jVar = (j50.j) this.f41904d;
            this.f41904d = jVar;
            this.f41903c = 1;
            jVar.e(view, this);
            return aVar;
        }
        o40.w wVar = o40.w.f31517a;
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sc.b(obj);
            return wVar;
        }
        j50.j jVar2 = (j50.j) this.f41904d;
        sc.b(obj);
        if (view instanceof ViewGroup) {
            this.f41904d = null;
            this.f41903c = 2;
            jVar2.getClass();
            z zVar = new z(new s0((ViewGroup) view), r0.f41898b);
            if (zVar.f41929d.hasNext()) {
                jVar2.f24850d = zVar;
                jVar2.f24848b = 2;
                jVar2.f24851e = this;
                Intrinsics.checkNotNullParameter(this, "frame");
                obj2 = aVar;
            } else {
                obj2 = wVar;
            }
            if (obj2 != aVar) {
                obj2 = wVar;
            }
            if (obj2 == aVar) {
                return aVar;
            }
        }
        return wVar;
    }
}
