package oc;

import android.app.PendingIntent;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PendingIntent f32519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32520c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b(PendingIntent pendingIntent, boolean z5) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f32519b = pendingIntent;
        this.f32520c = z5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            b bVar = (b) ((a) obj);
            if (this.f32519b.equals(bVar.f32519b) && this.f32520c == bVar.f32520c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f32519b.hashCode() ^ 1000003) * 1000003) ^ (true != this.f32520c ? 1237 : 1231);
    }

    public final String toString() {
        return df.f.n(df.f.o("ReviewInfo{pendingIntent=", this.f32519b.toString(), ", isNoOp="), this.f32520c, "}");
    }
}
