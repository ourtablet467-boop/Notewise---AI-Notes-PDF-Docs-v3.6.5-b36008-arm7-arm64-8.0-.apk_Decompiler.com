package q6;

import android.net.NetworkRequest;
import com.huawei.hms.network.embedded.c4;
import h6.z;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f36640b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f36641a;

    static {
        Intrinsics.checkNotNullExpressionValue(z.b("NetworkRequestCompat"), "tagWithPrefix(...)");
    }

    public f(NetworkRequest networkRequest) {
        this.f36641a = networkRequest;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof f) && Intrinsics.areEqual(this.f36641a, ((f) obj).f36641a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f36641a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f36641a + c4.f11940l;
    }
}
