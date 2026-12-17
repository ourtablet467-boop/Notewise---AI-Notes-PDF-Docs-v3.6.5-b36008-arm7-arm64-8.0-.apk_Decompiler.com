package pu;

import android.graphics.Paint;
import na.wd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Paint f35742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Paint f35743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Paint f35744c;

    static {
        Paint paintC = a2.b.c(true, true);
        Paint.Style style = Paint.Style.FILL;
        paintC.setStyle(style);
        paintC.setColor(wd.m("#ffff00"));
        paintC.setAlpha(90);
        f35742a = paintC;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(style);
        paint.setColor(wd.m("#ff8000"));
        paint.setAlpha(90);
        f35743b = paint;
        Paint paintC2 = a2.b.c(true, true);
        paintC2.setStyle(Paint.Style.STROKE);
        paintC2.setStrokeJoin(Paint.Join.ROUND);
        paintC2.setStrokeWidth(8.0f);
        paintC2.setColor(wd.m("#ff8000"));
        f35744c = paintC2;
    }
}
