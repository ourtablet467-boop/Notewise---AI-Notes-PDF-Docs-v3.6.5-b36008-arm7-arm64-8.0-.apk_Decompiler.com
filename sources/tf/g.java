package tf;

import java.util.Collections;
import java.util.Map;
import oa.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static g f40364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f40365b;

    static {
        f fVar = new f();
        fVar.put(461L, "FIREPERF_AUTOPUSH");
        fVar.put(462L, "FIREPERF");
        fVar.put(675L, "FIREPERF_INTERNAL_LOW");
        fVar.put(676L, "FIREPERF_INTERNAL_HIGH");
        f40365b = Collections.unmodifiableMap(fVar);
    }

    @Override // oa.e0
    public final String a() {
        return "com.google.firebase.perf.LogSourceName";
    }
}
