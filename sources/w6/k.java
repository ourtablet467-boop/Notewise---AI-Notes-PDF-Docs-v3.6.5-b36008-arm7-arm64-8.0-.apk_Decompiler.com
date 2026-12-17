package w6;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends g7.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Path f44017q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final g7.a f44018r;

    public k(t6.h hVar, g7.a aVar) {
        super(hVar, (PointF) aVar.f20372b, (PointF) aVar.f20373c, aVar.f20374d, aVar.f20375e, aVar.f20376f, aVar.f20377g, aVar.f20378h);
        this.f44018r = aVar;
        d();
    }

    public final void d() {
        Object obj;
        Object obj2 = this.f20373c;
        Object obj3 = this.f20372b;
        boolean z5 = (obj2 == null || obj3 == null || !((PointF) obj3).equals(((PointF) obj2).x, ((PointF) obj2).y)) ? false : true;
        if (obj3 != null && (obj = this.f20373c) != null && !z5) {
            PointF pointF = (PointF) obj3;
            PointF pointF2 = (PointF) obj;
            g7.a aVar = this.f44018r;
            PointF pointF3 = aVar.f20384o;
            PointF pointF4 = aVar.f20385p;
            Matrix matrix = f7.i.f19096a;
            Path path = new Path();
            path.moveTo(pointF.x, pointF.y);
            if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
                path.lineTo(pointF2.x, pointF2.y);
            } else {
                float f10 = pointF3.x + pointF.x;
                float f11 = pointF.y + pointF3.y;
                float f12 = pointF2.x;
                float f13 = f12 + pointF4.x;
                float f14 = pointF2.y;
                path.cubicTo(f10, f11, f13, f14 + pointF4.y, f12, f14);
            }
            this.f44017q = path;
        }
    }
}
