package eu;

import android.graphics.PointF;
import com.onesignal.common.threading.sag.isCTHrQmz;
import java.util.Objects;
import uc.d1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends k2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f18330d = new j(null, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f18331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f18332c;

    public j(i iVar, h hVar) {
        this.f18331b = iVar;
        this.f18332c = hVar;
    }

    public static j m0(PointF pointF) {
        return new j(null, new h(pointF, false, null));
    }

    public static j n0(d1 d1Var, Float f10, Float f11, PointF pointF, PointF pointF2) {
        return new j(new i(d1Var, f10, f11, pointF, pointF2), null);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (Objects.equals(this.f18331b, jVar.f18331b) && Objects.equals(this.f18332c, jVar.f18332c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f18332c) + (Objects.hashCode(this.f18331b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f18331b, this.f18332c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(j.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append(isCTHrQmz.aXv);
        return sb2.toString();
    }
}
