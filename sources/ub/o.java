package ub;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f41100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f41101d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WeakReference f41103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public zb.d f41104g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f41098a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mb.a f41099b = new mb.a(this, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f41102e = true;

    public o(n nVar) {
        this.f41103f = new WeakReference(null);
        this.f41103f = new WeakReference(nVar);
    }

    public final float a(String str) {
        if (!this.f41102e) {
            return this.f41100c;
        }
        b(str);
        return this.f41100c;
    }

    public final void b(String str) {
        TextPaint textPaint = this.f41098a;
        float fAbs = 0.0f;
        this.f41100c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        if (str != null) {
            fAbs = Math.abs(textPaint.getFontMetrics().ascent);
        }
        this.f41101d = fAbs;
        this.f41102e = false;
    }

    public final void c(zb.d dVar, Context context) {
        if (this.f41104g != dVar) {
            this.f41104g = dVar;
            if (dVar != null) {
                TextPaint textPaint = this.f41098a;
                mb.a aVar = this.f41099b;
                dVar.e(context, textPaint, aVar);
                n nVar = (n) this.f41103f.get();
                if (nVar != null) {
                    textPaint.drawableState = nVar.getState();
                }
                dVar.d(context, textPaint, aVar);
                this.f41102e = true;
            }
            n nVar2 = (n) this.f41103f.get();
            if (nVar2 != null) {
                nVar2.a();
                nVar2.onStateChange(nVar2.getState());
            }
        }
    }
}
