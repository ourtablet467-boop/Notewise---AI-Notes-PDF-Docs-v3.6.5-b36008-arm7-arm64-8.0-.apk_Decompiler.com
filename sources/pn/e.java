package pn;

import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Predicate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f35472c;

    public /* synthetic */ e(long j11, int i11) {
        this.f35471b = i11;
        this.f35472c = j11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f35471b) {
            case 0:
                return this.f35472c - ((Long) ((Map.Entry) obj).getValue()).longValue() > h.f35476f;
            default:
                return this.f35472c - ((qn.j) obj).f36831b > qn.k.f36833d.toMillis();
        }
    }
}
