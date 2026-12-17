package tf;

import oa.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d f40362a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized d c() {
        try {
            if (f40362a == null) {
                f40362a = new d();
            }
        } finally {
        }
        return f40362a;
    }

    @Override // oa.e0
    public final String a() {
        return "com.google.firebase.perf.ExperimentTTID";
    }

    @Override // oa.e0
    public final String b() {
        return "experiment_app_start_ttid";
    }
}
