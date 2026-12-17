package ae;

import com.huawei.hms.network.embedded.c4;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f312c;

    public c(String sessionId, long j11, Map additionalCustomKeys) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(additionalCustomKeys, "additionalCustomKeys");
        this.f310a = sessionId;
        this.f311b = j11;
        this.f312c = additionalCustomKeys;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.areEqual(this.f310a, cVar.f310a) && this.f311b == cVar.f311b && Intrinsics.areEqual(this.f312c, cVar.f312c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f312c.hashCode() + df.f.c(this.f310a.hashCode() * 31, 31, this.f311b);
    }

    public final String toString() {
        return "EventMetadata(sessionId=" + this.f310a + ", timestamp=" + this.f311b + ", additionalCustomKeys=" + this.f312c + c4.f11940l;
    }
}
