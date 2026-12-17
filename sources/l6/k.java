package l6;

import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import na.sc;
import o40.w;
import p6.p;
import q50.d0;
import q50.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k implements q50.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27141d;

    public /* synthetic */ k(int i11, Object obj, Object obj2) {
        this.f27139b = i11;
        this.f27140c = obj;
        this.f27141d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:60:0x0163  */
    /* JADX WARN: Code duplicated, block: B:62:0x0168  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r2v14, types: [d50.b, v40.i] */
    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    @Override // q50.i
    public final Object c(Object obj, t40.c cVar) {
        y yVar;
        Object obj2;
        Object obj3;
        k kVar;
        d0 d0Var;
        Object obj4;
        q50.i iVar;
        switch (this.f27139b) {
            case 0:
                ((g) this.f27140c).a((p) this.f27141d, (c) obj);
                return w.f31517a;
            case 1:
                if (cVar instanceof y) {
                    yVar = (y) cVar;
                    int i11 = yVar.f36628d;
                    if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                        yVar.f36628d = i11 - IntCompanionObject.MIN_VALUE;
                    } else {
                        yVar = new y(this, cVar);
                    }
                } else {
                    yVar = new y(this, cVar);
                }
                Object obj5 = yVar.f36627c;
                u40.a aVar = u40.a.f40975b;
                int i12 = yVar.f36628d;
                boolean z5 = true;
                if (i12 != 0) {
                    if (i12 == 1) {
                        Object obj6 = yVar.f36630f;
                        k kVar2 = yVar.f36626b;
                        sc.b(obj5);
                        obj3 = obj6;
                        kVar = kVar2;
                        obj2 = obj5;
                    } else {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kVar = yVar.f36626b;
                        sc.b(obj5);
                    }
                    if (z5) {
                        return w.f31517a;
                    }
                    throw new AbortFlowException(kVar);
                }
                sc.b(obj5);
                g1.p pVar = (g1.p) this.f27140c;
                yVar.f36626b = this;
                yVar.f36630f = obj;
                yVar.f36628d = 1;
                InlineMarker.mark(6);
                Object objInvoke = pVar.invoke(obj, yVar);
                InlineMarker.mark(7);
                if (objInvoke == aVar) {
                    return aVar;
                }
                obj2 = objInvoke;
                obj3 = obj;
                kVar = this;
                if (((Boolean) obj2).booleanValue()) {
                    q50.i iVar2 = (q50.i) kVar.f27141d;
                    yVar.f36626b = kVar;
                    yVar.f36630f = null;
                    yVar.f36628d = 2;
                    if (iVar2.c(obj3, yVar) == aVar) {
                        return aVar;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    return w.f31517a;
                }
                throw new AbortFlowException(kVar);
            default:
                if (cVar instanceof d0) {
                    d0Var = (d0) cVar;
                    int i13 = d0Var.f36522c;
                    if ((i13 & IntCompanionObject.MIN_VALUE) != 0) {
                        d0Var.f36522c = i13 - IntCompanionObject.MIN_VALUE;
                    } else {
                        d0Var = new d0(this, cVar);
                    }
                } else {
                    d0Var = new d0(this, cVar);
                }
                Object obj7 = d0Var.f36521b;
                u40.a aVar2 = u40.a.f40975b;
                int i14 = d0Var.f36522c;
                if (i14 != 0) {
                    if (i14 == 1) {
                        iVar = d0Var.f36525f;
                        obj4 = d0Var.f36524e;
                        sc.b(obj7);
                    } else {
                        if (i14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        sc.b(obj7);
                    }
                }
                sc.b(obj7);
                q50.i iVar3 = (q50.i) this.f27140c;
                ?? r11 = (v40.i) this.f27141d;
                d0Var.f36524e = obj;
                d0Var.f36525f = iVar3;
                d0Var.f36522c = 1;
                InlineMarker.mark(6);
                Object objInvoke2 = r11.invoke(obj, d0Var);
                InlineMarker.mark(7);
                if (objInvoke2 == aVar2) {
                    return aVar2;
                }
                obj4 = obj;
                iVar = iVar3;
                d0Var.f36524e = null;
                d0Var.f36525f = null;
                d0Var.f36522c = 2;
                return iVar.c(obj4, d0Var) == aVar2 ? aVar2 : w.f31517a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(q50.i iVar, d50.b bVar) {
        this.f27139b = 2;
        this.f27140c = iVar;
        this.f27141d = (v40.i) bVar;
    }
}
