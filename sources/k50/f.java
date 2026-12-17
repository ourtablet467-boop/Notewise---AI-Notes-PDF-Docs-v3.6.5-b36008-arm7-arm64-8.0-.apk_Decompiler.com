package k50;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h50.f f25841b;

    public f(String value, h50.f range) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(range, "range");
        this.f25840a = value;
        this.f25841b = range;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f25840a, fVar.f25840a) && Intrinsics.areEqual(this.f25841b, fVar.f25841b);
    }

    public final int hashCode() {
        return this.f25841b.hashCode() + (this.f25840a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f25840a + ", range=" + this.f25841b + c4.f11940l;
    }
}
