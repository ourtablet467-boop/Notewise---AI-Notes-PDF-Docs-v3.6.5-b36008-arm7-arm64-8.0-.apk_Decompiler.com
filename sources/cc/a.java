package cc;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f4187i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f4188j = {0.0f, 0.5f, 1.0f};
    public static final int[] k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f4189l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f4191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f4192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f4196g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f4197h;

    public a() {
        Paint paint = new Paint();
        this.f4197h = paint;
        this.f4190a = new Paint();
        a(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f4191b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f4192c = new Paint(paint2);
    }

    public final void a(int i11) {
        this.f4193d = m0.a.h(i11, 68);
        this.f4194e = m0.a.h(i11, 20);
        this.f4195f = m0.a.h(i11, 0);
        this.f4190a.setColor(this.f4193d);
    }
}
