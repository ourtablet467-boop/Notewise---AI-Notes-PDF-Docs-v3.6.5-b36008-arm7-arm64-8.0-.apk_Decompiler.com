package k2;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f25543a;

    static {
        new SparseBooleanArray();
        tc.b.q(!false);
        n2.d0.F(0);
    }

    public k0(q qVar) {
        this.f25543a = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k0) {
            return this.f25543a.equals(((k0) obj).f25543a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f25543a.f25570a.hashCode();
    }
}
