package y1;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;
import u0.lb.gMKEqXwFUcyne;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.graphics.surface.a f45818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d50.a f45819b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f45818a, fVar.f45818a) && Intrinsics.areEqual(this.f45819b, fVar.f45819b);
    }

    public final int hashCode() {
        int iHashCode = this.f45818a.hashCode() * 31;
        d50.a aVar = this.f45819b;
        return iHashCode + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        return "CallbackEntry(surfaceControl=" + this.f45818a + ", callback=" + this.f45819b + c4.f11940l;
    }

    public f(androidx.graphics.surface.a aVar, d50.a aVar2) {
        Intrinsics.checkNotNullParameter(aVar, gMKEqXwFUcyne.FuNvZUSnsqT);
        this.f45818a = aVar;
        this.f45819b = aVar2;
    }
}
