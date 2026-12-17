package uc;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends t3 implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tc.k f41111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t3 f41112c;

    public a0(tc.k kVar, t3 t3Var) {
        this.f41111b = kVar;
        this.f41112c = t3Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        tc.k kVar = this.f41111b;
        return this.f41112c.compare(kVar.apply(obj), kVar.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            if (this.f41111b.equals(a0Var.f41111b) && this.f41112c.equals(a0Var.f41112c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f41111b, this.f41112c});
    }

    public final String toString() {
        return this.f41112c + ".onResultOf(" + this.f41111b + ")";
    }
}
