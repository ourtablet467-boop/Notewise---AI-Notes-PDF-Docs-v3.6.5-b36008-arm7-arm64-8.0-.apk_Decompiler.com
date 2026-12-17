package o40;

import com.huawei.hms.network.embedded.c4;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31494b;

    public static final Throwable a(Object obj) {
        if (obj instanceof i) {
            return ((i) obj).f31493b;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return Intrinsics.areEqual(this.f31494b, ((j) obj).f31494b);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f31494b;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f31494b;
        if (obj instanceof i) {
            return ((i) obj).toString();
        }
        return "Success(" + obj + c4.f11940l;
    }
}
