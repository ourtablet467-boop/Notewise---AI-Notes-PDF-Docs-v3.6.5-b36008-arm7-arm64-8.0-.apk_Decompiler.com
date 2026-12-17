package pn;

import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Predicate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f35474c;

    public /* synthetic */ f(h hVar, int i11) {
        this.f35473b = i11;
        this.f35474c = hVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean zContainsKey;
        String str = (String) obj;
        switch (this.f35473b) {
            case 0:
                zContainsKey = this.f35474c.f35479b.snapshot().containsKey(str);
                break;
            default:
                zContainsKey = this.f35474c.f35479b.snapshot().containsKey(str);
                break;
        }
        return !zContainsKey;
    }
}
