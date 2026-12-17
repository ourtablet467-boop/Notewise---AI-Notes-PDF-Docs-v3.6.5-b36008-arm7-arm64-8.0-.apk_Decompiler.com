package pu;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.Range;
import na.jd;
import na.xd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f35795a = (float) Math.toRadians(20.0d);

    public static boolean a(Path path, RectF rectF, Path path2, RectF rectF2) {
        if (RectF.intersects(rectF, rectF2) && !path2.isEmpty() && !rectF2.isEmpty() && !path.isEmpty() && !rectF.isEmpty()) {
            Region region = new Region();
            Region region2 = new Region();
            Region region3 = new Region();
            b(region3, rectF2);
            region.setPath(path, region3);
            b(region3, rectF2);
            boolean path3 = region2.setPath(path2, region3);
            if (!region2.quickReject(region)) {
                boolean zOp = region2.op(region, Region.Op.DIFFERENCE);
                boolean z5 = !zOp;
                if (zOp && !path3) {
                    Path path4 = new Path();
                    if (path4.op(path2, path, Path.Op.DIFFERENCE)) {
                        return path4.isEmpty();
                    }
                }
                return z5;
            }
        }
        return false;
    }

    public static void b(Region region, RectF rectF) {
        region.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public static boolean c(Path path, RectF rectF, Path path2, RectF rectF2) {
        boolean z5 = false;
        if (!rectF.isEmpty() && !rectF2.isEmpty() && !path.isEmpty() && !path2.isEmpty() && RectF.intersects(rectF, rectF2)) {
            Region region = new Region();
            Region region2 = new Region();
            Region region3 = new Region();
            b(region3, rectF);
            region.setPath(path, region3);
            b(region3, rectF2);
            boolean path3 = region2.setPath(path2, region3);
            if (!region.quickReject(region2) && region.op(region2, Region.Op.INTERSECT)) {
                z5 = true;
            }
            if (!z5 && !path3) {
                Path path4 = new Path();
                if (path4.op(path, path2, Path.Op.INTERSECT)) {
                    return !path4.isEmpty();
                }
            }
        }
        return z5;
    }

    public static boolean d(RectF rectF, float f10, float f11, float f12, float f13, float f14, float f15, Matrix matrix) {
        if (f10 == f13 && f11 == f14) {
            return e(rectF, f10, f11, Math.max(f12, f15), matrix);
        }
        Range range = b0.f35672a;
        float f16 = f12 / 2.0f;
        float f17 = f15 / 2.0f;
        RectF rectF2 = new RectF(Math.min(f10 - f16, f13 - f17), Math.min(f11 - f16, f14 - f17), Math.max(f10 + f16, f13 + f17), Math.max(f11 + f16, f14 + f17));
        matrix.mapRect(rectF2);
        if (!RectF.intersects(rectF2, rectF)) {
            return false;
        }
        float[] fArr = new float[40];
        float f18 = f13 - f10;
        float f19 = f14 - f11;
        float[] fArr2 = {f18, f19};
        fArr2[0] = -f19;
        fArr2[1] = f18;
        xd.h(fArr2, f16);
        float f21 = f35795a;
        jd.v(f10, f11, fArr2, f21, 10, fArr, 0);
        float f22 = f10 - f13;
        fArr2[0] = f22;
        float f23 = f11 - f14;
        fArr2[1] = f23;
        fArr2[0] = -f23;
        fArr2[1] = f22;
        xd.h(fArr2, f17);
        jd.v(f13, f14, fArr2, f21, 10, fArr, 20);
        matrix.mapPoints(fArr);
        return jd.q(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, fArr);
    }

    public static boolean e(RectF rectF, float f10, float f11, float f12, Matrix matrix) {
        float f13 = f12 / 2.0f;
        RectF rectF2 = new RectF(f10 - f13, f11 - f13, f10 + f13, f11 + f13);
        matrix.mapRect(rectF2);
        if (!RectF.intersects(rectF2, rectF)) {
            return false;
        }
        float[] fArr = new float[40];
        float[] fArr2 = {1.0f, 0.0f};
        xd.h(fArr2, f13);
        jd.v(f10, f11, fArr2, f35795a, 20, fArr, 0);
        matrix.mapPoints(fArr);
        return jd.q(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, fArr);
    }

    public static boolean f(RectF rectF, float f10, float f11, float f12, float f13, Matrix matrix) {
        RectF rectF2 = new RectF(f10 - f12, f11 - f13, f10 + f12, f11 + f13);
        matrix.mapRect(rectF2);
        if (!RectF.intersects(rectF2, rectF)) {
            return false;
        }
        float[] fArr = new float[40];
        jd.w(f10, f11, f12, f13, 0.0f, f35795a, 20, fArr, 0);
        matrix.mapPoints(fArr);
        return jd.q(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, fArr);
    }
}
