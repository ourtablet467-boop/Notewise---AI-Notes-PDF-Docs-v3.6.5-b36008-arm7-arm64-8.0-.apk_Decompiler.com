package z4;

import com.huawei.hms.network.embedded.c4;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f47407a;

    public b(long j11) {
        this.f47407a = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f47407a == ((b) obj).f47407a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f47407a);
    }

    public final String toString() {
        return "EGLSyncKHR(nativeHandle=" + this.f47407a + c4.f11940l;
    }
}
