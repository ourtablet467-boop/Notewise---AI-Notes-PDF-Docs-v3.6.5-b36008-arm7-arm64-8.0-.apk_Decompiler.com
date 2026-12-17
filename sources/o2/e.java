package o2;

import k2.g0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f31347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f31348b;

    public e(float f10, float f11) {
        tc.b.f(f10 >= -90.0f && f10 <= 90.0f && f11 >= -180.0f && f11 <= 180.0f, "Invalid latitude or longitude");
        this.f31347a = f10;
        this.f31348b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f31347a == eVar.f31347a && this.f31348b == eVar.f31348b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.valueOf(this.f31348b).hashCode() + ((Float.valueOf(this.f31347a).hashCode() + 527) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.f31347a + ", longitude=" + this.f31348b;
    }
}
