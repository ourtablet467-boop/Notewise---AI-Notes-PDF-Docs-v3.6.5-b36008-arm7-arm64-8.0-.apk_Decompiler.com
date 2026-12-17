package yd;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46290b;

    public t(String str, String str2) {
        this.f46289a = str;
        this.f46290b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (Intrinsics.areEqual(this.f46289a, tVar.f46289a) && Intrinsics.areEqual(this.f46290b, tVar.f46290b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        String str = this.f46289a;
        int iHashCode2 = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f46290b;
        if (str2 != null) {
            iHashCode = str2.hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FirebaseInstallationId(fid=");
        sb2.append(this.f46289a);
        sb2.append(", authToken=");
        return n2.q.k(sb2, this.f46290b, c4.f11940l);
    }
}
