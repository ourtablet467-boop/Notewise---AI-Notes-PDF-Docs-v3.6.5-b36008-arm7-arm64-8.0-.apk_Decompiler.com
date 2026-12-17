package o40;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f31486c = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31487b = 131850;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d other = (d) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.f31487b - other.f31487b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        d dVar = obj instanceof d ? (d) obj : null;
        return dVar != null && this.f31487b == dVar.f31487b;
    }

    public final int hashCode() {
        return this.f31487b;
    }

    public final String toString() {
        return "2.3.10";
    }
}
