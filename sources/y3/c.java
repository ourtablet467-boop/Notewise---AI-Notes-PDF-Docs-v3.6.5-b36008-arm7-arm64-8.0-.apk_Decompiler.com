package y3;

import k2.g0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f45929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f45930b;

    public c(int i11, float f10) {
        this.f45929a = f10;
        this.f45930b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f45929a == cVar.f45929a && this.f45930b == cVar.f45930b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f45929a).hashCode() + 527) * 31) + this.f45930b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.f45929a + ", svcTemporalLayerCount=" + this.f45930b;
    }
}
