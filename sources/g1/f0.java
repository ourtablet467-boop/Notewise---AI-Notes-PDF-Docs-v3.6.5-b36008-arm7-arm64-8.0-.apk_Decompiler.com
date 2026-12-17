package g1;

import java.io.IOException;
import kotlin.jvm.internal.Ref;
import la.p8;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends v40.i implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ref.IntRef f19647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f19649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref.IntRef f19650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f19651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f19652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f19653h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(Ref.IntRef intRef, g0 g0Var, Object obj, boolean z5, t40.c cVar) {
        super(2, cVar);
        this.f19650e = intRef;
        this.f19651f = g0Var;
        this.f19652g = obj;
        this.f19653h = z5;
    }

    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        f0 f0Var = new f0(this.f19650e, this.f19651f, this.f19652g, this.f19653h, cVar);
        f0Var.f19649d = obj;
        return f0Var;
    }

    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        return ((f0) create((n0) obj, (t40.c) obj2)).invokeSuspend(o40.w.f31517a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // v40.a
    public final Object invokeSuspend(Object obj) throws IOException {
        n0 n0Var;
        Ref.IntRef intRef;
        int iHashCode;
        u40.a aVar = u40.a.f40975b;
        int i11 = this.f19648c;
        o40.w wVar = o40.w.f31517a;
        Object obj2 = this.f19652g;
        g0 g0Var = this.f19651f;
        Ref.IntRef intRef2 = this.f19650e;
        if (i11 == 0) {
            sc.b(obj);
            n0 n0Var2 = (n0) this.f19649d;
            q0 q0VarH = g0Var.h();
            this.f19649d = n0Var2;
            this.f19647b = intRef2;
            this.f19648c = 1;
            Object objA = q0VarH.a(this);
            if (objA != aVar) {
                n0Var = n0Var2;
                obj = objA;
                intRef = intRef2;
            }
            return aVar;
        }
        if (i11 == 1) {
            intRef = this.f19647b;
            n0Var = (n0) this.f19649d;
            sc.b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sc.b(obj);
        }
        if (this.f19653h) {
            c7.d dVar = g0Var.f19663h;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            dVar.Y(new c(iHashCode, intRef2.element, obj2));
        }
        return wVar;
        intRef.element = ((Number) obj).intValue();
        this.f19649d = null;
        this.f19647b = null;
        this.f19648c = 2;
        if (n0Var.f19670c.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
        Object objA2 = p8.a(n0Var.f19668a, new d0(n0Var, obj2, null), this);
        if (objA2 != aVar) {
            objA2 = wVar;
        }
        if (objA2 == aVar) {
            return aVar;
        }
        if (this.f19653h) {
            c7.d dVar2 = g0Var.f19663h;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            dVar2.Y(new c(iHashCode, intRef2.element, obj2));
        }
        return wVar;
    }
}
