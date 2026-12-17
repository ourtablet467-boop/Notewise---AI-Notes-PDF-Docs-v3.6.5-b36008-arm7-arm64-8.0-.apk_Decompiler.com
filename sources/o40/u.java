package o40;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f31514c = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final short f31515b;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.compare(this.f31515b & 65535, ((u) obj).f31515b & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            return this.f31515b == ((u) obj).f31515b;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f31515b);
    }

    public final String toString() {
        return String.valueOf(this.f31515b & 65535);
    }
}
