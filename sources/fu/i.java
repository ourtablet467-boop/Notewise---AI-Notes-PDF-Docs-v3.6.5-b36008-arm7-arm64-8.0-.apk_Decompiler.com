package fu;

import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f19480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f19481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f19482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f19483f;

    public i(float f10, float f11, float f12, float f13, float[] fArr) {
        this.f19479b = f10;
        this.f19480c = f11;
        this.f19481d = f12;
        this.f19482e = f13;
        this.f19483f = fArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f19479b == iVar.f19479b && this.f19480c == iVar.f19480c && this.f19481d == iVar.f19481d && this.f19482e == iVar.f19482e && Objects.equals(this.f19483f, iVar.f19483f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f19483f) + a2.b.a(a2.b.a(a2.b.a(Float.hashCode(this.f19479b) * 31, this.f19480c, 31), this.f19481d, 31), this.f19482e, 31);
    }

    public final void m0(Canvas canvas, boolean z5) {
        canvas.drawLine(this.f19479b, this.f19480c, this.f19481d, this.f19482e, z5 ? pu.d.f35707v : pu.d.f35708w);
        int i11 = 0;
        while (true) {
            float[] fArr = this.f19483f;
            if (i11 >= fArr.length / 2) {
                return;
            }
            int i12 = i11 * 2;
            float f10 = fArr[i12];
            float f11 = fArr[i12 + 1];
            float f12 = f10 - 5.0f;
            float f13 = f11 + 5.0f;
            float f14 = f10 + 5.0f;
            float f15 = f11 - 5.0f;
            Paint paint = pu.d.f35708w;
            canvas.drawLine(f12, f13, f14, f15, paint);
            canvas.drawLine(f14, f13, f12, f15, paint);
            i11++;
        }
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f19479b), Float.valueOf(this.f19480c), Float.valueOf(this.f19481d), Float.valueOf(this.f19482e), this.f19483f};
        String[] strArrSplit = "b;c;d;e;f".length() == 0 ? new String[0] : "b;c;d;e;f".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(i.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
