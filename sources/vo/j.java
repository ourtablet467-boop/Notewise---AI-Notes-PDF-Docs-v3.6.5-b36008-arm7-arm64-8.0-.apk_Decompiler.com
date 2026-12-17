package vo;

import java.util.HashSet;
import java.util.function.Predicate;
import xy.s1;
import xy.w1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Predicate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f43502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashSet f43503c;

    public /* synthetic */ j(HashSet hashSet, int i11) {
        this.f43502b = i11;
        this.f43503c = hashSet;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f43502b) {
            case 0:
                return this.f43503c.contains(((s1) obj).getId());
            case 1:
                return this.f43503c.contains((String) obj);
            case 2:
                return this.f43503c.contains(((w1) obj).getPageId());
            case 3:
                return !this.f43503c.contains(((xs.d) obj).getUserId());
            case 4:
                return this.f43503c.contains(((bo.l) obj).q());
            default:
                return !this.f43503c.contains(((bo.l) obj).getId());
        }
    }
}
