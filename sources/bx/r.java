package bx;

import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements Predicate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ dx.c f3771c;

    public /* synthetic */ r(dx.c cVar, int i11) {
        this.f3770b = i11;
        this.f3771c = cVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        dx.c cVar = (dx.c) obj;
        switch (this.f3770b) {
            case 0:
                return cVar.B().equals(this.f3771c.B());
            case 1:
                return cVar.B().equals(this.f3771c.B());
            default:
                return cVar.t().equals(dx.t.SUBSCRIPTION_BILLING_PERIOD_YEARLY) && cVar.B().equals(this.f3771c.B());
        }
    }
}
