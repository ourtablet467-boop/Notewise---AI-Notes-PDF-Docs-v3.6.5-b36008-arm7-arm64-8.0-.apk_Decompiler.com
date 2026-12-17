package nu;

import android.util.Pair;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ay.e f31030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ay.e f31031c;

    public /* synthetic */ e(ay.e eVar, ay.e eVar2, int i11) {
        this.f31029a = i11;
        this.f31030b = eVar;
        this.f31031c = eVar2;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f31029a) {
            case 0:
                Map map = (Map) obj2;
                ay.e eVar = this.f31030b;
                ay.e eVar2 = this.f31031c;
                if (map != null) {
                    map.compute(eVar.f1825a, new e(eVar, eVar2, 1));
                    return map;
                }
                HashMap map2 = new HashMap();
                map2.put(eVar.f1825a, new Pair(eVar, eVar2));
                return map2;
            default:
                Pair pair = (Pair) obj2;
                ay.e eVar3 = this.f31031c;
                return pair == null ? new Pair(this.f31030b, eVar3) : new Pair((ay.e) pair.first, eVar3);
        }
    }
}
