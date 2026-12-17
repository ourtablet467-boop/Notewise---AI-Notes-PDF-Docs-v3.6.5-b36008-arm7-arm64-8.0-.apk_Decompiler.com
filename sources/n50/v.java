package n50;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f29881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f29882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d50.c f29883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f29884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f29885e;

    public v(Object obj, k kVar, d50.c cVar, Object obj2, Throwable th2) {
        this.f29881a = obj;
        this.f29882b = kVar;
        this.f29883c = cVar;
        this.f29884d = obj2;
        this.f29885e = th2;
    }

    public static v a(v vVar, k kVar, Throwable th2, int i11) {
        Object obj = vVar.f29881a;
        if ((i11 & 2) != 0) {
            kVar = vVar.f29882b;
        }
        k kVar2 = kVar;
        d50.c cVar = vVar.f29883c;
        Object obj2 = vVar.f29884d;
        if ((i11 & 16) != 0) {
            th2 = vVar.f29885e;
        }
        return new v(obj, kVar2, cVar, obj2, th2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.areEqual(this.f29881a, vVar.f29881a) && Intrinsics.areEqual(this.f29882b, vVar.f29882b) && Intrinsics.areEqual(this.f29883c, vVar.f29883c) && Intrinsics.areEqual(this.f29884d, vVar.f29884d) && Intrinsics.areEqual(this.f29885e, vVar.f29885e);
    }

    public final int hashCode() {
        Object obj = this.f29881a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        k kVar = this.f29882b;
        int iHashCode2 = (iHashCode + (kVar == null ? 0 : kVar.hashCode())) * 31;
        d50.c cVar = this.f29883c;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        Object obj2 = this.f29884d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th2 = this.f29885e;
        return iHashCode4 + (th2 != null ? th2.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f29881a + ", cancelHandler=" + this.f29882b + ", onCancellation=" + this.f29883c + ", idempotentResume=" + this.f29884d + ", cancelCause=" + this.f29885e + c4.f11940l;
    }

    public /* synthetic */ v(Object obj, k kVar, d50.c cVar, Throwable th2, int i11) {
        this(obj, (i11 & 2) != 0 ? null : kVar, (i11 & 4) != 0 ? null : cVar, (Object) null, (i11 & 16) != 0 ? null : th2);
    }
}
