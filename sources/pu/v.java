package pu;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.Range;
import cy.u7;
import java.util.AbstractCollection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Range f35799a = new Range(100, 500);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Range f35800b = new Range(1, 5);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Paint f35801c;

    static {
        Paint paintC = a2.b.c(true, true);
        paintC.setStyle(Paint.Style.STROKE);
        paintC.setStrokeJoin(Paint.Join.ROUND);
        paintC.setStrokeCap(Paint.Cap.ROUND);
        paintC.setColor(-1);
        paintC.setStrokeWidth(4.0f);
        f35801c = paintC;
    }

    public static Paint a(int i11) {
        Paint paintC = a2.b.c(true, true);
        paintC.setStyle(Paint.Style.STROKE);
        paintC.setStrokeJoin(Paint.Join.ROUND);
        paintC.setStrokeCap(Paint.Cap.ROUND);
        paintC.setColor(i11);
        paintC.setStrokeWidth(12.0f);
        return paintC;
    }

    public static Paint b(int i11, int i12) {
        Paint paintC = a2.b.c(true, true);
        paintC.setStyle(Paint.Style.STROKE);
        paintC.setStrokeJoin(Paint.Join.ROUND);
        paintC.setStrokeCap(Paint.Cap.ROUND);
        paintC.setColor(i11);
        paintC.setStrokeWidth(i12 <= 0 ? 12.0f : i12);
        return paintC;
    }

    public static Paint c(int i11) {
        Paint paintC = a2.b.c(true, true);
        paintC.setStyle(Paint.Style.STROKE);
        paintC.setStrokeJoin(Paint.Join.ROUND);
        paintC.setStrokeCap(Paint.Cap.ROUND);
        paintC.setColor(-1);
        paintC.setStrokeWidth(i11 <= 0 ? 4.0f : i11);
        return paintC;
    }

    public static Paint d(int i11) {
        Paint paintC = a2.b.c(true, true);
        paintC.setStyle(Paint.Style.STROKE);
        paintC.setStrokeJoin(Paint.Join.ROUND);
        paintC.setStrokeCap(Paint.Cap.ROUND);
        paintC.setColor(i11);
        paintC.setStrokeWidth(12.0f);
        paintC.setMaskFilter(new BlurMaskFilter(16.0f, BlurMaskFilter.Blur.NORMAL));
        return paintC;
    }

    public static Paint e(int i11, int i12, int i13) {
        Paint paintC = a2.b.c(true, true);
        paintC.setStyle(Paint.Style.STROKE);
        paintC.setStrokeJoin(Paint.Join.ROUND);
        paintC.setStrokeCap(Paint.Cap.ROUND);
        paintC.setColor(i11);
        paintC.setStrokeWidth(i12 <= 0 ? 12.0f : i12);
        paintC.setMaskFilter(new BlurMaskFilter(i13 <= 0 ? 16.0f : i13, BlurMaskFilter.Blur.NORMAL));
        return paintC;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static av.e f(u7 u7Var, float f10, float f11) {
        int iOrdinal = u7Var.v().ordinal();
        if (iOrdinal == 1) {
            return new av.d(u7Var, f10, f11);
        }
        if (iOrdinal == 2) {
            return new av.a(u7Var, f10, f11);
        }
        if (iOrdinal == 3) {
            return new av.b(u7Var, f10, f11);
        }
        throw new IllegalArgumentException("Invalid pointer mode");
    }

    public static void g(Canvas canvas, AbstractCollection abstractCollection, Paint paint, Paint paint2) {
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            av.c cVar = (av.c) it.next();
            Path path = cVar.f1662a;
            paint.setStrokeWidth(cVar.f1664c * 16.0f);
            canvas.drawPath(path, paint);
        }
        Iterator it2 = abstractCollection.iterator();
        while (it2.hasNext()) {
            av.c cVar2 = (av.c) it2.next();
            Path path2 = cVar2.f1662a;
            paint2.setStrokeWidth(cVar2.f1664c * 12.0f);
            canvas.drawPath(path2, paint2);
        }
        Iterator it3 = abstractCollection.iterator();
        while (it3.hasNext()) {
            av.c cVar3 = (av.c) it3.next();
            Path path3 = cVar3.f1662a;
            float f10 = cVar3.f1664c * 4.0f;
            Paint paint3 = f35801c;
            paint3.setStrokeWidth(f10);
            canvas.drawPath(path3, paint3);
            paint3.setStrokeWidth(4.0f);
        }
    }
}
