package dc;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class h extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f16751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c0 f16752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public qb.a f16753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f16754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f16755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f16756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f16757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Rect f16758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f16759i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f16760j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16761l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f16762m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f16763n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f16764o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16765p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f16766q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Paint.Style f16767r;

    public h(o oVar) {
        this.f16754d = null;
        this.f16755e = null;
        this.f16756f = null;
        this.f16757g = PorterDuff.Mode.SRC_IN;
        this.f16758h = null;
        this.f16759i = 1.0f;
        this.f16760j = 1.0f;
        this.f16761l = 255;
        this.f16762m = 0.0f;
        this.f16763n = 0.0f;
        this.f16764o = 0;
        this.f16765p = 0;
        this.f16766q = 0;
        this.f16767r = Paint.Style.FILL_AND_STROKE;
        this.f16751a = oVar;
        this.f16753c = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        j jVar = new j(this);
        jVar.f16774g = true;
        jVar.f16775h = true;
        return jVar;
    }

    public h(h hVar) {
        this.f16754d = null;
        this.f16755e = null;
        this.f16756f = null;
        this.f16757g = PorterDuff.Mode.SRC_IN;
        this.f16758h = null;
        this.f16759i = 1.0f;
        this.f16760j = 1.0f;
        this.f16761l = 255;
        this.f16762m = 0.0f;
        this.f16763n = 0.0f;
        this.f16764o = 0;
        this.f16765p = 0;
        this.f16766q = 0;
        this.f16767r = Paint.Style.FILL_AND_STROKE;
        this.f16751a = hVar.f16751a;
        this.f16752b = hVar.f16752b;
        this.f16753c = hVar.f16753c;
        this.k = hVar.k;
        this.f16754d = hVar.f16754d;
        this.f16755e = hVar.f16755e;
        this.f16757g = hVar.f16757g;
        this.f16756f = hVar.f16756f;
        this.f16761l = hVar.f16761l;
        this.f16759i = hVar.f16759i;
        this.f16766q = hVar.f16766q;
        this.f16764o = hVar.f16764o;
        this.f16760j = hVar.f16760j;
        this.f16762m = hVar.f16762m;
        this.f16763n = hVar.f16763n;
        this.f16765p = hVar.f16765p;
        this.f16767r = hVar.f16767r;
        if (hVar.f16758h != null) {
            this.f16758h = new Rect(hVar.f16758h);
        }
    }
}
