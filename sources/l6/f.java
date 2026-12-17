package l6;

import com.huawei.hms.network.embedded.c4;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f27128e;

    public f(boolean z5, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f27124a = z5;
        this.f27125b = z11;
        this.f27126c = z12;
        this.f27127d = z13;
        this.f27128e = z14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f27124a == fVar.f27124a && this.f27125b == fVar.f27125b && this.f27126c == fVar.f27126c && this.f27127d == fVar.f27127d && this.f27128e == fVar.f27128e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27128e) + k2.a.U(k2.a.U(k2.a.U(Boolean.hashCode(this.f27124a) * 31, 31, this.f27125b), 31, this.f27126c), 31, this.f27127d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkState(isConnected=");
        sb2.append(this.f27124a);
        sb2.append(", isValidated=");
        sb2.append(this.f27125b);
        sb2.append(", isMetered=");
        sb2.append(this.f27126c);
        sb2.append(", isNotRoaming=");
        sb2.append(this.f27127d);
        sb2.append(", isBlocked=");
        return a2.b.l(sb2, this.f27128e, c4.f11940l);
    }
}
