package lg;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;
import n2.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27711a;

    public e(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.f27711a = sessionId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e) && Intrinsics.areEqual(this.f27711a, ((e) obj).f27711a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f27711a.hashCode();
    }

    public final String toString() {
        return q.k(new StringBuilder("SessionDetails(sessionId="), this.f27711a, c4.f11940l);
    }
}
