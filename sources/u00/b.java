package u00;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f40622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f40623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f40624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f40625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f40626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f40627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f40628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f40629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f40630j = false;

    public b(String str, f fVar, f fVar2) {
        this.f40621a = str;
        this.f40622b = fVar;
        this.f40623c = fVar2;
        fVar.getClass();
        this.f40624d = null;
    }

    public final boolean a() {
        return this.f40625e != null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    public final void b() {
        Rect rect;
        if (this.f40627g != 0) {
            this.f40629i = false;
            Rect rectD = this.f40623c.d(this);
            this.f40625e.setBounds(rectD);
            this.f40625e.setCallback(this.f40626f);
            setBounds(rectD);
            invalidateSelf();
            return;
        }
        this.f40629i = true;
        Drawable drawable = this.f40625e;
        if (drawable != null) {
            rect = drawable.getBounds();
            if (rect.isEmpty()) {
                rect = new Rect(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                if (rect.isEmpty()) {
                    rect = new Rect(0, 0, 1, 1);
                }
            }
        } else {
            rect = new Rect(0, 0, 1, 1);
        }
        setBounds(rect);
    }

    public final void c(d dVar) {
        this.f40626f = dVar == null ? null : new a(this, dVar);
        super.setCallback(dVar);
        a aVar = this.f40626f;
        f fVar = this.f40622b;
        if (aVar == null) {
            Drawable drawable = this.f40625e;
            if (drawable != null) {
                drawable.setCallback(null);
                Object obj = this.f40625e;
                if (obj instanceof Animatable) {
                    Animatable animatable = (Animatable) obj;
                    boolean zIsRunning = animatable.isRunning();
                    this.f40630j = zIsRunning;
                    if (zIsRunning) {
                        animatable.stop();
                    }
                }
            }
            fVar.a(this);
            return;
        }
        Drawable drawable2 = this.f40625e;
        if (drawable2 != null && drawable2.getCallback() == null) {
            this.f40625e.setCallback(this.f40626f);
        }
        Drawable drawable3 = this.f40625e;
        boolean z5 = drawable3 == null || drawable3 == this.f40624d;
        if (drawable3 != null) {
            drawable3.setCallback(this.f40626f);
            Object obj2 = this.f40625e;
            if ((obj2 instanceof Animatable) && this.f40630j) {
                ((Animatable) obj2).start();
            }
        }
        if (z5) {
            fVar.c(this);
        }
    }

    public final void d(Drawable drawable) {
        this.f40630j = false;
        Drawable drawable2 = this.f40625e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f40625e = drawable;
        b();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (a()) {
            this.f40625e.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        if (a()) {
            return this.f40625e.getIntrinsicHeight();
        }
        return 1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        if (a()) {
            return this.f40625e.getIntrinsicWidth();
        }
        return 1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (a()) {
            return this.f40625e.getOpacity();
        }
        return -2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AsyncDrawable{destination='");
        sb2.append(this.f40621a);
        sb2.append("', imageSize=null, result=");
        sb2.append(this.f40625e);
        sb2.append(", canvasWidth=");
        sb2.append(this.f40627g);
        sb2.append(", textSize=");
        sb2.append(this.f40628h);
        sb2.append(", waitingForDimensions=");
        return a2.b.l(sb2, this.f40629i, '}');
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
