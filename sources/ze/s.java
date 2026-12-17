package ze;

import com.huawei.hms.network.embedded.c4;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f47949a;

    public s(long j11) {
        this.f47949a = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof s) && this.f47949a == ((s) obj).f47949a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f47949a);
    }

    public final String toString() {
        return "LongValue(value=" + this.f47949a + c4.f11940l;
    }
}
