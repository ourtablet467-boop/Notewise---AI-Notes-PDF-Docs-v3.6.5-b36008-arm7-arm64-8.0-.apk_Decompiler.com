package kg;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f26421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f26422b;

    public q0(z0 sessionData, b applicationInfo) {
        n eventType = n.SESSION_START;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        this.f26421a = sessionData;
        this.f26422b = applicationInfo;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof q0) {
                q0 q0Var = (q0) obj;
                n nVar = n.SESSION_START;
                if (Intrinsics.areEqual(this.f26421a, q0Var.f26421a) && Intrinsics.areEqual(this.f26422b, q0Var.f26422b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f26422b.hashCode() + ((this.f26421a.hashCode() + (n.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + n.SESSION_START + ", sessionData=" + this.f26421a + ", applicationInfo=" + this.f26422b + c4.f11940l;
    }
}
