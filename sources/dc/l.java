package dc;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f16795a;

    public l(float f10) {
        this.f16795a = f10;
    }

    @Override // dc.d
    public final float a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f16795a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof l) && this.f16795a == ((l) obj).f16795a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f16795a)});
    }

    public final String toString() {
        return a2.b.g((int) (this.f16795a * 100.0f), "%", new StringBuilder());
    }
}
