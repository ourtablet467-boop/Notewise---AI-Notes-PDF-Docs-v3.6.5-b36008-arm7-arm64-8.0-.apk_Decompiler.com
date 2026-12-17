package o40;

import kotlin.jvm.internal.Intrinsics;
import na.tc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f31510c = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31511b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Intrinsics.compare(this.f31511b ^ Long.MIN_VALUE, ((r) obj).f31511b ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f31511b == ((r) obj).f31511b;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f31511b);
    }

    public final String toString() {
        return tc.a(10, this.f31511b);
    }
}
