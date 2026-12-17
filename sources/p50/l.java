package p50;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f34327b = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34328a;

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return Intrinsics.areEqual(this.f34328a, ((l) obj).f34328a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f34328a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f34328a;
        if (obj instanceof j) {
            return ((j) obj).toString();
        }
        return "Value(" + obj + c4.f11940l;
    }
}
