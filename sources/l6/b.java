package l6;

import com.huawei.hms.network.embedded.c4;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27120a;

    public b(int i11) {
        this.f27120a = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof b) && this.f27120a == ((b) obj).f27120a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27120a);
    }

    public final String toString() {
        return k2.a.X(new StringBuilder("ConstraintsNotMet(reason="), this.f27120a, c4.f11940l);
    }
}
