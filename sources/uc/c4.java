package uc;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c4 extends t3 implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t3 f41147b;

    public c4(t3 t3Var) {
        this.f41147b = t3Var;
    }

    @Override // uc.t3
    public final t3 a() {
        return this.f41147b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f41147b.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c4) {
            return this.f41147b.equals(((c4) obj).f41147b);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f41147b.hashCode();
    }

    public final String toString() {
        return this.f41147b + ".reverse()";
    }
}
