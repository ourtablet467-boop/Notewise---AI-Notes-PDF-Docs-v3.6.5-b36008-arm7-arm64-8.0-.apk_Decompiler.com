package o40;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f31507c = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31508b;

    public static String a(int i11) {
        return String.valueOf(((long) i11) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Intrinsics.compare(this.f31508b ^ IntCompanionObject.MIN_VALUE, ((p) obj).f31508b ^ IntCompanionObject.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f31508b == ((p) obj).f31508b;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31508b);
    }

    public final String toString() {
        return a(this.f31508b);
    }
}
