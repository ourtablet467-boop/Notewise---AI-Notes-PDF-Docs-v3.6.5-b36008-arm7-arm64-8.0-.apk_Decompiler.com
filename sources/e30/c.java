package e30;

import co.e;
import co.q;
import cy.i0;
import cy.o0;
import fu.j;
import java.util.function.ToDoubleFunction;
import jz.v;
import jz.x;
import xy.d3;
import xy.h3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements ToDoubleFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17705a;

    public /* synthetic */ c(int i11) {
        this.f17705a = i11;
    }

    @Override // java.util.function.ToDoubleFunction
    public final double applyAsDouble(Object obj) {
        switch (this.f17705a) {
            case 0:
                return ((Double) obj).doubleValue();
            case 1:
                return ((i0) obj).w();
            case 2:
                return ((j) obj).f19484b;
            case 3:
                return ((x) obj).m().p();
            case 4:
                return ((v) obj).p().v();
            case 5:
                return ((e) obj).i();
            case 6:
                return ((h3) obj).r();
            case 7:
                return ((d3) obj).q();
            case 8:
                return ((q) obj).h();
            default:
                return ((o0) obj).p();
        }
    }
}
