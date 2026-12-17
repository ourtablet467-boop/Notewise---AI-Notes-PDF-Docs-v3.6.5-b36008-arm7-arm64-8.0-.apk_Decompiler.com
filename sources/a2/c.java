package a2;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sd.d f37a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f38b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f39c;

    public c(sd.d bufferProvider, boolean z5) {
        Intrinsics.checkNotNullParameter(bufferProvider, "bufferProvider");
        this.f37a = bufferProvider;
        this.f38b = null;
        this.f39c = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.areEqual(this.f37a, cVar.f37a) && Intrinsics.areEqual(this.f38b, cVar.f38b) && this.f39c == cVar.f39c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f37a.hashCode() * 31;
        e eVar = this.f38b;
        return Boolean.hashCode(this.f39c) + ((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Entry(bufferProvider=");
        sb2.append(this.f37a);
        sb2.append(", releaseFence=");
        sb2.append(this.f38b);
        sb2.append(", isAvailable=");
        return b.l(sb2, this.f39c, c4.f11940l);
    }
}
