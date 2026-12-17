package o40;

import com.huawei.hms.network.embedded.c4;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Throwable f31493b;

    public i(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.f31493b = exception;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return Intrinsics.areEqual(this.f31493b, ((i) obj).f31493b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f31493b.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f31493b + c4.f11940l;
    }
}
