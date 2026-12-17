package h6;

import android.net.NetworkRequest;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f22076j = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f22077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q6.f f22078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f22079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f22081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f22082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f22083g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f22084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set f22085i;

    public f() {
        a0 requiredNetworkType = a0.f22052b;
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        p40.u contentUriTriggers = p40.u.f34279b;
        Intrinsics.checkNotNullParameter(contentUriTriggers, "contentUriTriggers");
        this.f22078b = new q6.f(null);
        this.f22077a = requiredNetworkType;
        this.f22079c = false;
        this.f22080d = false;
        this.f22081e = false;
        this.f22082f = false;
        this.f22083g = -1L;
        this.f22084h = -1L;
        this.f22085i = contentUriTriggers;
    }

    public final NetworkRequest a() {
        return (NetworkRequest) this.f22078b.f36641a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(f.class, obj.getClass())) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f22079c == fVar.f22079c && this.f22080d == fVar.f22080d && this.f22081e == fVar.f22081e && this.f22082f == fVar.f22082f && this.f22083g == fVar.f22083g && this.f22084h == fVar.f22084h && Intrinsics.areEqual(a(), fVar.a()) && this.f22077a == fVar.f22077a) {
            return Intrinsics.areEqual(this.f22085i, fVar.f22085i);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.f22077a.hashCode() * 31) + (this.f22079c ? 1 : 0)) * 31) + (this.f22080d ? 1 : 0)) * 31) + (this.f22081e ? 1 : 0)) * 31) + (this.f22082f ? 1 : 0)) * 31;
        long j11 = this.f22083g;
        int i11 = (iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f22084h;
        int iHashCode2 = (this.f22085i.hashCode() + ((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31)) * 31;
        NetworkRequest networkRequestA = a();
        return iHashCode2 + (networkRequestA != null ? networkRequestA.hashCode() : 0);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + this.f22077a + ", requiresCharging=" + this.f22079c + ", requiresDeviceIdle=" + this.f22080d + ", requiresBatteryNotLow=" + this.f22081e + ", requiresStorageNotLow=" + this.f22082f + ", contentTriggerUpdateDelayMillis=" + this.f22083g + ", contentTriggerMaxDelayMillis=" + this.f22084h + ", contentUriTriggers=" + this.f22085i + ", }";
    }

    public f(q6.f requiredNetworkRequestCompat, a0 requiredNetworkType, boolean z5, boolean z11, boolean z12, boolean z13, long j11, long j12, Set contentUriTriggers) {
        Intrinsics.checkNotNullParameter(requiredNetworkRequestCompat, "requiredNetworkRequestCompat");
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        Intrinsics.checkNotNullParameter(contentUriTriggers, "contentUriTriggers");
        this.f22078b = requiredNetworkRequestCompat;
        this.f22077a = requiredNetworkType;
        this.f22079c = z5;
        this.f22080d = z11;
        this.f22081e = z12;
        this.f22082f = z13;
        this.f22083g = j11;
        this.f22084h = j12;
        this.f22085i = contentUriTriggers;
    }

    public f(f other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.f22079c = other.f22079c;
        this.f22080d = other.f22080d;
        this.f22078b = other.f22078b;
        this.f22077a = other.f22077a;
        this.f22081e = other.f22081e;
        this.f22082f = other.f22082f;
        this.f22085i = other.f22085i;
        this.f22083g = other.f22083g;
        this.f22084h = other.f22084h;
    }
}
