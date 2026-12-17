package eu;

import android.graphics.PointF;
import java.util.Objects;
import uc.d1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1 f18319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f18320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f18321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PointF f18322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PointF f18323f;

    public i(d1 d1Var, Float f10, Float f11, PointF pointF, PointF pointF2) {
        this.f18319b = d1Var;
        this.f18320c = f10;
        this.f18321d = f11;
        this.f18322e = pointF;
        this.f18323f = pointF2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f18319b.equals(iVar.f18319b) && Objects.equals(this.f18320c, iVar.f18320c) && Objects.equals(this.f18321d, iVar.f18321d) && Objects.equals(this.f18322e, iVar.f18322e) && Objects.equals(this.f18323f, iVar.f18323f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f18323f) + ((Objects.hashCode(this.f18322e) + ((Objects.hashCode(this.f18321d) + ((Objects.hashCode(this.f18320c) + (this.f18319b.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f18319b, this.f18320c, this.f18321d, this.f18322e, this.f18323f};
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
