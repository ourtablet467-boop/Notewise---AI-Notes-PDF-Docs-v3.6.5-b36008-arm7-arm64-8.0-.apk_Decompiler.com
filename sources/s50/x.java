package s50;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements t40.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadLocal f38991b;

    public x(ThreadLocal threadLocal) {
        this.f38991b = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && Intrinsics.areEqual(this.f38991b, ((x) obj).f38991b);
    }

    public final int hashCode() {
        return this.f38991b.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f38991b + c4.f11940l;
    }
}
