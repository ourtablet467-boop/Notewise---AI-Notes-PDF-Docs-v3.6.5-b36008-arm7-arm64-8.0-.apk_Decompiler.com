package kg;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f26391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f26392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f26393c;

    public k(j performance, j crashlytics, double d11) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
        this.f26391a = performance;
        this.f26392b = crashlytics;
        this.f26393c = d11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f26391a == kVar.f26391a && this.f26392b == kVar.f26392b && Double.compare(this.f26393c, kVar.f26393c) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f26393c) + ((this.f26392b.hashCode() + (this.f26391a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DataCollectionStatus(performance=" + this.f26391a + ", crashlytics=" + this.f26392b + ", sessionSamplingRate=" + this.f26393c + c4.f11940l;
    }
}
