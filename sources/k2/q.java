package k2;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f25570a;

    public q(SparseBooleanArray sparseBooleanArray) {
        this.f25570a = sparseBooleanArray;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q) {
            return this.f25570a.equals(((q) obj).f25570a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f25570a.hashCode();
    }
}
