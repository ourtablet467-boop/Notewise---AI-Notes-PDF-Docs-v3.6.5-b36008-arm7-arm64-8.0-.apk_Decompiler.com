package e;

import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0 f17372c;

    public /* synthetic */ z(g0 g0Var, int i11) {
        this.f17371b = i11;
        this.f17372c = g0Var;
    }

    @Override // d50.a
    public final Object invoke(Object obj) {
        Object objPrevious;
        Object objPrevious2;
        c backEvent = (c) obj;
        switch (this.f17371b) {
            case 0:
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                g0 g0Var = this.f17372c;
                p40.h hVar = g0Var.f17338b;
                ListIterator listIterator = hVar.listIterator(hVar.a());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!((y) objPrevious).f17368a);
                y yVar = (y) objPrevious;
                if (g0Var.f17339c != null) {
                    g0Var.b();
                }
                g0Var.f17339c = yVar;
                if (yVar != null) {
                    yVar.d(backEvent);
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(backEvent, "backEvent");
                g0 g0Var2 = this.f17372c;
                y yVar2 = g0Var2.f17339c;
                if (yVar2 == null) {
                    p40.h hVar2 = g0Var2.f17338b;
                    ListIterator listIterator2 = hVar2.listIterator(hVar2.a());
                    do {
                        if (!listIterator2.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator2.previous();
                    } while (!((y) objPrevious2).f17368a);
                    yVar2 = (y) objPrevious2;
                }
                if (yVar2 != null) {
                    yVar2.c(backEvent);
                }
                break;
        }
        return o40.w.f31517a;
    }
}
