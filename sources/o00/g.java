package o00;

import f00.l0;
import f00.m0;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f00.x f31262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f31263b;

    public g(f00.x xVar, l0 l0Var) {
        tc.b.k(xVar, "delegate");
        this.f31262a = xVar;
        tc.b.k(l0Var, "healthListener");
        this.f31263b = l0Var;
    }

    @Override // f00.x
    public final f00.b c() {
        f00.b bVarC = this.f31262a.c();
        bVarC.getClass();
        Boolean bool = Boolean.TRUE;
        IdentityHashMap identityHashMap = new IdentityHashMap(1);
        identityHashMap.put(m0.f18843d, bool);
        for (Map.Entry entry : bVarC.f18736a.entrySet()) {
            if (!identityHashMap.containsKey(entry.getKey())) {
                identityHashMap.put((f00.a) entry.getKey(), entry.getValue());
            }
        }
        return new f00.b(identityHashMap);
    }

    @Override // f00.x
    public final void o(l0 l0Var) {
        this.f31262a.o(new f(this, l0Var, 0));
    }

    @Override // o00.b
    public final f00.x q() {
        return this.f31262a;
    }
}
