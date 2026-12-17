package kg;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f26479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f26480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f26481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f26482g;

    public z0(String sessionId, String firstSessionId, int i11, long j11, k dataCollectionStatus, String firebaseInstallationId, String firebaseAuthenticationToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        Intrinsics.checkNotNullParameter(dataCollectionStatus, "dataCollectionStatus");
        Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.f26476a = sessionId;
        this.f26477b = firstSessionId;
        this.f26478c = i11;
        this.f26479d = j11;
        this.f26480e = dataCollectionStatus;
        this.f26481f = firebaseInstallationId;
        this.f26482g = firebaseAuthenticationToken;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        if (Intrinsics.areEqual(this.f26476a, z0Var.f26476a) && Intrinsics.areEqual(this.f26477b, z0Var.f26477b) && this.f26478c == z0Var.f26478c && this.f26479d == z0Var.f26479d && Intrinsics.areEqual(this.f26480e, z0Var.f26480e) && Intrinsics.areEqual(this.f26481f, z0Var.f26481f) && Intrinsics.areEqual(this.f26482g, z0Var.f26482g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f26482g.hashCode() + k2.a.T((this.f26480e.hashCode() + df.f.c(n2.q.b(this.f26478c, k2.a.T(this.f26476a.hashCode() * 31, 31, this.f26477b), 31), 31, this.f26479d)) * 31, 31, this.f26481f);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionInfo(sessionId=");
        sb2.append(this.f26476a);
        sb2.append(", firstSessionId=");
        sb2.append(this.f26477b);
        sb2.append(", sessionIndex=");
        sb2.append(this.f26478c);
        sb2.append(", eventTimestampUs=");
        sb2.append(this.f26479d);
        sb2.append(", dataCollectionStatus=");
        sb2.append(this.f26480e);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f26481f);
        sb2.append(", firebaseAuthenticationToken=");
        return n2.q.k(sb2, this.f26482g, c4.f11940l);
    }
}
