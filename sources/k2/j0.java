package k2;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j0 f25539d = new j0(1.0f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f25540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f25541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25542c;

    static {
        n2.d0.F(0);
        n2.d0.F(1);
    }

    public j0(float f10, float f11) {
        boolean z5 = false;
        tc.b.e(f10 > 0.0f);
        tc.b.e(f11 > 0.0f ? true : z5);
        this.f25540a = f10;
        this.f25541b = f11;
        this.f25542c = Math.round(f10 * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j0.class == obj.getClass()) {
            j0 j0Var = (j0) obj;
            if (this.f25540a == j0Var.f25540a && this.f25541b == j0Var.f25541b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f25541b) + ((Float.floatToRawIntBits(this.f25540a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f25540a), Float.valueOf(this.f25541b)};
        String str = n2.d0.f29648a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
