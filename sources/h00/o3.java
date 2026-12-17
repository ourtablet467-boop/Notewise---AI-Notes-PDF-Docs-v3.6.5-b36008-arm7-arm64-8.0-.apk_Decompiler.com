package h00;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f00.d f21239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f00.y0 f21240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.p000firebaseauthapi.s0 f21241c;

    public o3(com.google.android.gms.internal.p000firebaseauthapi.s0 s0Var, f00.y0 y0Var, f00.d dVar) {
        tc.b.k(s0Var, "method");
        this.f21241c = s0Var;
        tc.b.k(y0Var, "headers");
        this.f21240b = y0Var;
        tc.b.k(dVar, "callOptions");
        this.f21239a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o3.class == obj.getClass()) {
            o3 o3Var = (o3) obj;
            if (tc.b.r(this.f21239a, o3Var.f21239a) && tc.b.r(this.f21240b, o3Var.f21240b) && tc.b.r(this.f21241c, o3Var.f21241c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21239a, this.f21240b, this.f21241c});
    }

    public final String toString() {
        return "[method=" + this.f21241c + " headers=" + this.f21240b + " callOptions=" + this.f21239a + "]";
    }
}
