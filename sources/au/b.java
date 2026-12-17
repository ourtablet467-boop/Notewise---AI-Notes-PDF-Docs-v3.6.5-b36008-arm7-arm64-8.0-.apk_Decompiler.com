package au;

import android.graphics.PointF;
import android.graphics.RectF;
import ap.e;
import es.c;
import es.h;
import java.util.Optional;
import na.kd;
import z.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f1650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f1651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f1652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f1653e;

    public b(int i11, c cVar, PointF pointF, PointF pointF2) {
        this.f1649a = i11;
        this.f1650b = cVar;
        this.f1651c = pointF == null ? null : new PointF(pointF.x, pointF.y);
        this.f1652d = pointF2 == null ? null : new PointF(pointF2.x, pointF2.y);
        this.f1653e = null;
    }

    public static Optional a(String str, PointF pointF, h hVar) {
        String str2 = str;
        if (str2 == null) {
            str2 = (String) hVar.d().orElse(null);
        }
        if (str2 == null) {
            return Optional.empty();
        }
        if (pointF == null) {
            return hVar.i(str2).map(new e(8));
        }
        return (kd.n(pointF.x) && kd.n(pointF.y)) ? hVar.i(str2).map(new a(pointF, 1)) : Optional.empty();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final PointF b() {
        RectF rectF;
        int iE = d.e(this.f1649a);
        c cVar = this.f1650b;
        if (iE == 0) {
            return new PointF(cVar.f18244b.centerX(), cVar.f18244b.centerY());
        }
        if (iE == 1) {
            PointF pointF = this.f1651c;
            if (pointF != null) {
                return new PointF(pointF.x, pointF.y);
            }
        } else if (iE == 2) {
            PointF pointF2 = this.f1652d;
            if (pointF2 != null) {
                float[] fArr = {pointF2.x, pointF2.y};
                cVar.p().mapPoints(fArr);
                return new PointF(fArr[0], fArr[1]);
            }
        } else if (iE == 3 && (rectF = this.f1653e) != null) {
            return new PointF(rectF.centerX(), rectF.centerY());
        }
        throw new IllegalStateException("Unexpected insert target state");
    }
}
