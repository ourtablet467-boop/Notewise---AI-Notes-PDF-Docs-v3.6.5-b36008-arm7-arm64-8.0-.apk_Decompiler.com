package ez;

import cy.w3;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Predicate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ dz.d f18696c;

    public /* synthetic */ c(dz.d dVar, int i11) {
        this.f18695b = i11;
        this.f18696c = dVar;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f18695b) {
            case 0:
                w3 w3Var = ((fz.b) obj).f19537c;
                return w3Var != null && w3Var.getPageId().equals(this.f18696c.r().p());
            default:
                return ((w3) ((Map.Entry) obj).getValue()).getPageId().equals(this.f18696c.r().p());
        }
    }
}
