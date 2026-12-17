package o40;

import kotlin.jvm.internal.Intrinsics;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f31504c = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f31505b;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.compare(this.f31505b & MessagePack.Code.EXT_TIMESTAMP, ((n) obj).f31505b & MessagePack.Code.EXT_TIMESTAMP);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f31505b == ((n) obj).f31505b;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f31505b);
    }

    public final String toString() {
        return String.valueOf(this.f31505b & MessagePack.Code.EXT_TIMESTAMP);
    }
}
