package f7;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f19045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f19046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f19047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f19049e = null;

    public a(a aVar) {
        this.f19045a = 0.0f;
        this.f19046b = 0.0f;
        this.f19047c = 0.0f;
        this.f19048d = 0;
        this.f19045a = aVar.f19045a;
        this.f19046b = aVar.f19046b;
        this.f19047c = aVar.f19047c;
        this.f19048d = aVar.f19048d;
    }

    public final void a(int i11, b7.h hVar) {
        int iAlpha = Color.alpha(this.f19048d);
        int iC = g.c(i11);
        Matrix matrix = i.f19096a;
        int i12 = (int) ((((iAlpha / 255.0f) * iC) / 255.0f) * 255.0f);
        if (i12 <= 0) {
            hVar.clearShadowLayer();
        } else {
            hVar.setShadowLayer(Math.max(this.f19045a, Float.MIN_VALUE), this.f19046b, this.f19047c, Color.argb(i12, Color.red(this.f19048d), Color.green(this.f19048d), Color.blue(this.f19048d)));
        }
    }

    public final void b(int i11) {
        this.f19048d = Color.argb(Math.round((g.c(i11) * Color.alpha(this.f19048d)) / 255.0f), Color.red(this.f19048d), Color.green(this.f19048d), Color.blue(this.f19048d));
    }

    public final void c(Matrix matrix) {
        if (this.f19049e == null) {
            this.f19049e = new float[2];
        }
        float[] fArr = this.f19049e;
        fArr[0] = this.f19046b;
        fArr[1] = this.f19047c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f19049e;
        this.f19046b = fArr2[0];
        this.f19047c = fArr2[1];
        this.f19045a = matrix.mapRadius(this.f19045a);
    }
}
