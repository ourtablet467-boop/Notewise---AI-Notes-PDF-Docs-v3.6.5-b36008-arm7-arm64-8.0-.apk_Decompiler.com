package dc;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f16725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f16726b;

    public b(float f10, d dVar) {
        while (dVar instanceof b) {
            dVar = ((b) dVar).f16725a;
            f10 += ((b) dVar).f16726b;
        }
        this.f16725a = dVar;
        this.f16726b = f10;
    }

    @Override // dc.d
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f16725a.a(rectF) + this.f16726b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f16725a.equals(bVar.f16725a) && this.f16726b == bVar.f16726b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f16725a, Float.valueOf(this.f16726b)});
    }
}
