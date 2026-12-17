package bf;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3082a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f3083b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3084c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.protobuf.m f3085d = com.google.protobuf.m.f9914c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3086e = false;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final d0 a() {
        ie.d dVar = we.h.f44206d;
        ie.d dVarA = dVar;
        ie.d dVarA2 = dVarA;
        ie.d dVarA3 = dVarA2;
        for (Map.Entry entry : this.f3083b.entrySet()) {
            we.h hVar = (we.h) entry.getKey();
            te.e eVar = (te.e) entry.getValue();
            int iOrdinal = eVar.ordinal();
            if (iOrdinal == 0) {
                dVarA3 = dVarA3.a(hVar);
            } else if (iOrdinal == 1) {
                dVarA = dVarA.a(hVar);
            } else {
                if (iOrdinal != 2) {
                    la.y.a("Encountered invalid change type: %s", eVar);
                    throw null;
                }
                dVarA2 = dVarA2.a(hVar);
            }
        }
        return new d0(this.f3085d, this.f3086e, dVarA, dVarA2, dVarA3);
    }
}
