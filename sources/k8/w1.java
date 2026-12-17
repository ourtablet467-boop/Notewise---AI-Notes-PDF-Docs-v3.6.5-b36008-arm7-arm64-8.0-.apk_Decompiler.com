package k8;

import android.graphics.Paint;
import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r0 f26117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f26118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f26120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f26121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ev.m f26122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ev.m f26123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26124h;

    public w1() {
        Paint paint = new Paint();
        this.f26120d = paint;
        paint.setFlags(193);
        paint.setHinting(0);
        paint.setStyle(Paint.Style.FILL);
        Typeface typeface = Typeface.DEFAULT;
        paint.setTypeface(typeface);
        Paint paint2 = new Paint();
        this.f26121e = paint2;
        paint2.setFlags(193);
        paint2.setHinting(0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setTypeface(typeface);
        this.f26117a = r0.a();
    }

    public w1(w1 w1Var) {
        this.f26118b = w1Var.f26118b;
        this.f26119c = w1Var.f26119c;
        this.f26120d = new Paint(w1Var.f26120d);
        this.f26121e = new Paint(w1Var.f26121e);
        ev.m mVar = w1Var.f26122f;
        if (mVar != null) {
            this.f26122f = new ev.m(mVar);
        }
        ev.m mVar2 = w1Var.f26123g;
        if (mVar2 != null) {
            this.f26123g = new ev.m(mVar2);
        }
        this.f26124h = w1Var.f26124h;
        try {
            this.f26117a = (r0) w1Var.f26117a.clone();
        } catch (CloneNotSupportedException unused) {
            this.f26117a = r0.a();
        }
    }
}
