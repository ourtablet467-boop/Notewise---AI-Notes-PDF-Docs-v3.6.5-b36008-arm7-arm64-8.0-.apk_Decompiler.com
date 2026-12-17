package bu;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import uc.c1;
import uc.f1;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f3649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f3650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f3651c;

    public c(f1 f1Var, RectF rectF) {
        Path path = new Path();
        this.f3650b = path;
        this.f3651c = new RectF();
        if (!f1Var.isEmpty()) {
            c1 c1VarK = f1.k();
            PointF pointFB = b((PointF) f1Var.get(0), rectF);
            float f10 = pointFB.x;
            float f11 = pointFB.y;
            c1VarK.d(pointFB);
            path.moveTo(pointFB.x, pointFB.y);
            float f12 = f11;
            float f13 = f12;
            float fMax = f10;
            for (int i11 = 1; i11 < f1Var.size(); i11++) {
                PointF pointFB2 = b((PointF) f1Var.get(i11), rectF);
                if (!pointFB.equals(pointFB2)) {
                    float fMin = Math.min(f10, pointFB2.x);
                    float fMin2 = Math.min(f12, pointFB2.y);
                    fMax = Math.max(fMax, pointFB2.x);
                    float fMax2 = Math.max(f13, pointFB2.y);
                    this.f3650b.lineTo(pointFB2.x, pointFB2.y);
                    c1VarK.d(pointFB2);
                    f13 = fMax2;
                    f12 = fMin2;
                    f10 = fMin;
                    pointFB = pointFB2;
                }
            }
            f1 f1VarG = c1VarK.g();
            if (f1VarG.size() >= 3) {
                this.f3649a = f1VarG;
                this.f3650b.close();
                this.f3651c.set(f10, f12, fMax, f13);
                return;
            }
        }
        int i12 = f1.f41183c;
        this.f3649a = w3.f41348e;
        this.f3650b.reset();
    }

    public static PointF b(PointF pointF, RectF rectF) {
        return rectF.contains(pointF.x, pointF.y) ? pointF : new PointF(Math.min(Math.max(pointF.x, rectF.left), rectF.right), Math.min(Math.max(pointF.y, rectF.top), rectF.bottom));
    }

    @Override // bu.a
    public final Path a() {
        return this.f3650b;
    }

    @Override // bu.a
    public final RectF getBoundingBox() {
        return this.f3651c;
    }

    @Override // bu.a
    public final boolean isEmpty() {
        RectF rectF = this.f3651c;
        Region region = new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        region.setPath(this.f3650b, region);
        return region.isEmpty();
    }
}
