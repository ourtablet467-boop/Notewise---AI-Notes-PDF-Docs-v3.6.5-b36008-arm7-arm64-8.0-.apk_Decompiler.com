package re;

import io.ably.lib.platform.Oq.tgIawRYiTG;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f38151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f38152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f38153d = 104857600;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f38154e;

    public x(j00.b bVar) {
        this.f38150a = (String) bVar.f24402c;
        this.f38151b = bVar.f24400a;
        this.f38152c = bVar.f24401b;
        this.f38154e = (d0) bVar.f24403d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x.class != obj.getClass()) {
            return false;
        }
        x xVar = (x) obj;
        if (this.f38151b == xVar.f38151b && this.f38152c == xVar.f38152c && this.f38153d == xVar.f38153d && this.f38150a.equals(xVar.f38150a)) {
            return Objects.equals(this.f38154e, xVar.f38154e);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f38150a.hashCode() * 31) + (this.f38151b ? 1 : 0)) * 31) + (this.f38152c ? 1 : 0)) * 31;
        long j11 = this.f38153d;
        int i11 = (iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        d0 d0Var = this.f38154e;
        return i11 + (d0Var != null ? d0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FirebaseFirestoreSettings{host=");
        sb2.append(this.f38150a);
        sb2.append(", sslEnabled=");
        sb2.append(this.f38151b);
        sb2.append(", persistenceEnabled=");
        sb2.append(this.f38152c);
        sb2.append(", cacheSizeBytes=");
        sb2.append(this.f38153d);
        sb2.append(", cacheSettings=");
        d0 d0Var = this.f38154e;
        sb2.append(d0Var);
        if (sb2.toString() == null) {
            return tgIawRYiTG.GiBSsEgrw;
        }
        return d0Var.toString() + "}";
    }
}
