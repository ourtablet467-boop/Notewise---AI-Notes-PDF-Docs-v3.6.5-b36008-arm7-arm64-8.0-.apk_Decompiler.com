package hu;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Predicate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f22544c;

    public /* synthetic */ g(int i11, HashMap map) {
        this.f22543b = i11;
        this.f22544c = map;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f22543b) {
            case 0:
                return this.f22544c.get(((Map.Entry) obj).getKey()) == null;
            default:
                return this.f22544c.containsKey(((wt.b) obj).f44535c);
        }
    }
}
