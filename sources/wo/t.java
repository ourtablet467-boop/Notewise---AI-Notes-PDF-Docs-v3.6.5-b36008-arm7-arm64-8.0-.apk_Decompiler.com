package wo;

import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t implements Supplier {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f44413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f44414c;

    public /* synthetic */ t(c0 c0Var, int i11) {
        this.f44413b = i11;
        this.f44414c = c0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f44413b) {
            case 0:
                com.google.common.util.concurrent.d dVar = this.f44414c.f44324r;
                return Boolean.valueOf(dVar == null || dVar.isCancelled());
            case 1:
                com.google.common.util.concurrent.d dVar2 = this.f44414c.f44324r;
                return Boolean.valueOf(dVar2 == null || dVar2.isCancelled());
            case 2:
                com.google.common.util.concurrent.d dVar3 = this.f44414c.f44324r;
                return Boolean.valueOf(dVar3 == null || dVar3.isCancelled());
            default:
                com.google.common.util.concurrent.d dVar4 = this.f44414c.f44324r;
                return Boolean.valueOf(dVar4 == null || dVar4.isCancelled());
        }
    }
}
