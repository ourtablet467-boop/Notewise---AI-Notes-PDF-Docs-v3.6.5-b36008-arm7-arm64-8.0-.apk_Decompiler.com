package nc;

import android.graphics.Path;
import android.graphics.PointF;
import oa.ta;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends ta {
    @Override // oa.ta
    public final Path a(float f10, float f11, float f12, float f13) {
        Path path = new Path();
        path.moveTo(f10, f11);
        PointF pointF = f11 > f13 ? new PointF(f12, f11) : new PointF(f10, f13);
        path.quadTo(pointF.x, pointF.y, f12, f13);
        return path;
    }
}
