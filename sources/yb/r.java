package yb;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r extends n {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final q f46148o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.gms.internal.p000firebaseauthapi.n f46149p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public x5.o f46150q;

    public r(Context context, e eVar, q qVar, com.google.android.gms.internal.p000firebaseauthapi.n nVar) {
        super(context, eVar);
        this.f46148o = qVar;
        this.f46149p = nVar;
        nVar.f5422b = this;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0121  */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        int i11;
        x5.o oVar;
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.f46131m)) {
            a aVar = this.f46123d;
            int i12 = 0;
            e eVar = this.f46122c;
            if (aVar != null && Settings.Global.getFloat(this.f46121b.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f && (oVar = this.f46150q) != null) {
                oVar.setBounds(getBounds());
                this.f46150q.setTint(eVar.f46053e[0]);
                this.f46150q.draw(canvas);
                return;
            }
            canvas.save();
            Rect bounds = getBounds();
            float fB = b();
            ObjectAnimator objectAnimator = this.f46124e;
            boolean z5 = objectAnimator != null && objectAnimator.isRunning();
            ObjectAnimator objectAnimator2 = this.f46125f;
            boolean z11 = objectAnimator2 != null && objectAnimator2.isRunning();
            q qVar = this.f46148o;
            qVar.f46143a.d();
            qVar.a(canvas, bounds, fB, z5, z11);
            int i13 = eVar.f46057i;
            int i14 = this.f46130l;
            boolean z12 = (eVar instanceof w) || ((eVar instanceof k) && ((k) eVar).f46105s);
            boolean z13 = z12 && i13 == 0 && !eVar.b(false);
            Paint paint = this.k;
            if (!z13) {
                if (z12) {
                    o oVar2 = (o) ((ArrayList) this.f46149p.f5423c).get(0);
                    o oVar3 = (o) n2.q.f(1, (ArrayList) this.f46149p.f5423c);
                    q qVar2 = this.f46148o;
                    if (qVar2 instanceof s) {
                        canvas2 = canvas;
                        i11 = i13;
                        qVar2.d(canvas2, paint, 0.0f, oVar2.f46132a, eVar.f46054f, i14, i11);
                        this.f46148o.d(canvas2, paint, oVar3.f46133b, 1.0f, eVar.f46054f, i14, i11);
                    } else {
                        i11 = i13;
                        canvas.save();
                        canvas.rotate(oVar3.f46138g);
                        canvas2 = canvas;
                        this.f46148o.d(canvas2, paint, oVar3.f46133b, oVar2.f46132a + 1.0f, eVar.f46054f, i14, i11);
                        canvas.restore();
                    }
                } else {
                    canvas2 = canvas;
                }
                while (i12 < ((ArrayList) this.f46149p.f5423c).size()) {
                    o oVar4 = (o) ((ArrayList) this.f46149p.f5423c).get(i12);
                    oVar4.f46137f = c();
                    this.f46148o.c(canvas, paint, oVar4, this.f46130l);
                    if (i12 <= 0 && !z13 && z12) {
                        this.f46148o.d(canvas2, paint, ((o) ((ArrayList) this.f46149p.f5423c).get(i12 - 1)).f46133b, oVar4.f46132a, eVar.f46054f, i14, i11);
                    }
                    i12++;
                    canvas2 = canvas;
                }
                canvas.restore();
            }
            canvas2 = canvas;
            this.f46148o.d(canvas2, paint, 0.0f, 1.0f, eVar.f46054f, i14, 0);
            i11 = i13;
            while (i12 < ((ArrayList) this.f46149p.f5423c).size()) {
                o oVar5 = (o) ((ArrayList) this.f46149p.f5423c).get(i12);
                oVar5.f46137f = c();
                this.f46148o.c(canvas, paint, oVar5, this.f46130l);
                if (i12 <= 0) {
                }
                i12++;
                canvas2 = canvas;
            }
            canvas.restore();
        }
    }

    @Override // yb.n
    public final boolean e(boolean z5, boolean z11, boolean z12) {
        x5.o oVar;
        boolean zE = super.e(z5, z11, z12);
        if (this.f46123d != null && Settings.Global.getFloat(this.f46121b.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f && (oVar = this.f46150q) != null) {
            return oVar.setVisible(z5, z11);
        }
        if (!isRunning()) {
            this.f46149p.d();
        }
        if (z5 && z12) {
            this.f46149p.x();
        }
        return zE;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f46148o.e();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f46148o.f();
    }
}
