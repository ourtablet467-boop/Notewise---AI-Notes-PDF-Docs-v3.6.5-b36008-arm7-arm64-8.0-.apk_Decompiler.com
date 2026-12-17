package n50;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends t40.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a0 f29780d = new a0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29781c;

    public b0() {
        super(f29780d);
        this.f29781c = "Room Invalidation Tracker Refresh";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b0) && Intrinsics.areEqual(this.f29781c, ((b0) obj).f29781c);
    }

    public final int hashCode() {
        return this.f29781c.hashCode();
    }

    public final String toString() {
        return n2.q.k(new StringBuilder("CoroutineName("), this.f29781c, c4.f11940l);
    }
}
