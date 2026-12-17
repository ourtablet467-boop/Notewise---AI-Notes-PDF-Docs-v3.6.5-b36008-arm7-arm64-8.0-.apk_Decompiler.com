package gu;

import android.graphics.RectF;
import cy.g9;
import na.jd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k2.a implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f20797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f20798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f20799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f20800e;

    public h(float f10, float f11, float f12, float f13) {
        this.f20797b = f10;
        this.f20798c = f11;
        this.f20799d = f12;
        this.f20800e = f13;
    }

    @Override // gu.j
    public final float H() {
        return this.f20799d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f20797b == hVar.f20797b && this.f20798c == hVar.f20798c && this.f20799d == hVar.f20799d && this.f20800e == hVar.f20800e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20800e) + a2.b.a(a2.b.a(Float.hashCode(this.f20797b) * 31, this.f20798c, 31), this.f20799d, 31);
    }

    @Override // gu.j
    public final RectF i() {
        float f10 = this.f20798c;
        float f11 = this.f20799d;
        return jd.b(this.f20797b, f10, f11, f11);
    }

    @Override // gu.j
    public final float k() {
        return this.f20800e;
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f20797b), Float.valueOf(this.f20798c), Float.valueOf(this.f20799d), Float.valueOf(this.f20800e)};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(h.class, sb2, "[");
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

    @Override // gu.j
    public final g9 type() {
        return g9.STROKE_POINT_TYPE_CIRCLE;
    }

    @Override // gu.j
    public final float x() {
        return this.f20797b;
    }

    @Override // gu.j
    public final float y() {
        return this.f20798c;
    }
}
