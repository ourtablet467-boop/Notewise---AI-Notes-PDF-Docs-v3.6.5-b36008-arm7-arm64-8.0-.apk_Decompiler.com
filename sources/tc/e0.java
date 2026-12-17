package tc;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements b0, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f40207b;

    public e0(Object obj) {
        this.f40207b = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e0) {
            return b.r(this.f40207b, ((e0) obj).f40207b);
        }
        return false;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f40207b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f40207b});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f40207b + ")";
    }
}
