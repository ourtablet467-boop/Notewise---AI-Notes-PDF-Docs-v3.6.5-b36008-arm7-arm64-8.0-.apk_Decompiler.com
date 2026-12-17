package ng;

import com.huawei.hms.network.embedded.c4;
import e60.q0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final g Companion = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f30739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Double f30740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f30741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f30742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f30743e;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public /* synthetic */ h(int i11, Boolean bool, Double d11, Integer num, Integer num2, Long l11) {
        if (31 != (i11 & 31)) {
            q0.g(i11, 31, f.f30738a.getDescriptor());
            throw null;
        }
        this.f30739a = bool;
        this.f30740b = d11;
        this.f30741c = num;
        this.f30742d = num2;
        this.f30743e = l11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Intrinsics.areEqual(this.f30739a, hVar.f30739a) && Intrinsics.areEqual((Object) this.f30740b, (Object) hVar.f30740b) && Intrinsics.areEqual(this.f30741c, hVar.f30741c) && Intrinsics.areEqual(this.f30742d, hVar.f30742d) && Intrinsics.areEqual(this.f30743e, hVar.f30743e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        Boolean bool = this.f30739a;
        int iHashCode2 = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d11 = this.f30740b;
        int iHashCode3 = (iHashCode2 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Integer num = this.f30741c;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f30742d;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l11 = this.f30743e;
        if (l11 != null) {
            iHashCode = l11.hashCode();
        }
        return iHashCode5 + iHashCode;
    }

    public final String toString() {
        return "SessionConfigs(sessionsEnabled=" + this.f30739a + ", sessionSamplingRate=" + this.f30740b + ", sessionTimeoutSeconds=" + this.f30741c + ", cacheDurationSeconds=" + this.f30742d + ", cacheUpdatedTimeSeconds=" + this.f30743e + c4.f11940l;
    }

    public h(Boolean bool, Double d11, Integer num, Integer num2, Long l11) {
        this.f30739a = bool;
        this.f30740b = d11;
        this.f30741c = num;
        this.f30742d = num2;
        this.f30743e = l11;
    }
}
