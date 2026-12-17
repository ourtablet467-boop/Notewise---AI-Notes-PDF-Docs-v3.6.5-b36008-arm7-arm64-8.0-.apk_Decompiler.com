package y70;

import android.graphics.Canvas;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f46002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Canvas f46003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f46004d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f46005e = 1.0d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f46006f = 1.0d;

    public a(a aVar, Canvas canvas) {
        this.f46002b = aVar;
        this.f46003c = canvas;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final a clone() {
        Canvas canvas = this.f46003c;
        a aVar = new a(this, canvas);
        double d11 = this.f46005e;
        double d12 = this.f46006f;
        aVar.f46005e = d11;
        aVar.f46006f = d12;
        aVar.f46004d = canvas.save();
        return aVar;
    }
}
