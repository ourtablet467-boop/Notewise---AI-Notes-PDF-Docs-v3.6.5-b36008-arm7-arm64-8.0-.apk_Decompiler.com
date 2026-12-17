package hp;

import java.util.List;
import java.util.function.IntPredicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v0 implements IntPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22463a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22465c;

    public /* synthetic */ v0(String str, pp.l lVar) {
        this.f22464b = str;
        this.f22465c = lVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.IntPredicate
    public final boolean test(int i11) {
        switch (this.f22463a) {
            case 0:
                return this.f22464b.equals(((pp.l) this.f22465c).J(i11).getId());
            default:
                return ((oz.q) ((List) this.f22465c).get(i11)).f33717b.equals(this.f22464b);
        }
    }

    public /* synthetic */ v0(List list, String str) {
        this.f22465c = list;
        this.f22464b = str;
    }
}
