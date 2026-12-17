package wo;

import cy.g5;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0 implements tc.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f44327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f44328c;

    public /* synthetic */ d0(AtomicReference atomicReference, int i11) {
        this.f44327b = i11;
        this.f44328c = atomicReference;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // tc.k, java.util.function.Function
    public final Object apply(Object obj) {
        g5 g5Var = (g5) obj;
        switch (this.f44327b) {
            case 0:
                vo.i.n((String) this.f44328c.get());
                break;
            default:
                vo.i.n((String) this.f44328c.get());
                break;
        }
        return g5Var;
    }
}
