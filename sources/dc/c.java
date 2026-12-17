package dc;

import android.graphics.RectF;
import java.util.Arrays;
import na.jf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f16735a;

    public c(float f10) {
        this.f16735a = f10;
    }

    @Override // dc.d
    public final float a(RectF rectF) {
        return jf.a(this.f16735a, 0.0f, Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c) && this.f16735a == ((c) obj).f16735a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f16735a)});
    }
}
