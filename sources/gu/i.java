package gu;

import android.graphics.RectF;
import bt.QGKR.VoPyuxrK;
import cy.g9;
import na.jd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k2.a implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f20801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f20802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f20803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f20804e;

    public i(float f10, float f11, float f12, float f13) {
        this.f20801b = f10;
        this.f20802c = f11;
        this.f20803d = f12;
        this.f20804e = f13;
    }

    @Override // gu.j
    public final float H() {
        return this.f20803d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f20801b == iVar.f20801b && this.f20802c == iVar.f20802c && this.f20803d == iVar.f20803d && this.f20804e == iVar.f20804e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20804e) + a2.b.a(a2.b.a(Float.hashCode(this.f20801b) * 31, this.f20802c, 31), this.f20803d, 31);
    }

    @Override // gu.j
    public final RectF i() {
        float f10 = this.f20803d / 2.0f;
        float f11 = f10 / 3.0f;
        return jd.b(this.f20801b, this.f20802c, f10 * 2.0f, f11 * 2.0f);
    }

    @Override // gu.j
    public final float k() {
        return this.f20804e;
    }

    @Override // gu.j
    public final g9 type() {
        return g9.STROKE_POINT_TYPE_ELLIPSE;
    }

    @Override // gu.j
    public final float x() {
        return this.f20801b;
    }

    @Override // gu.j
    public final float y() {
        return this.f20802c;
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f20801b), Float.valueOf(this.f20802c), Float.valueOf(this.f20803d), Float.valueOf(this.f20804e)};
        String str = VoPyuxrK.IBZgWD;
        String[] strArrSplit = str.length() == 0 ? new String[0] : str.split(";");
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
