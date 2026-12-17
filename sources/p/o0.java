package p;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends l0.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f33912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f33913i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ WeakReference f33914j;
    public final /* synthetic */ s0 k;

    public o0(s0 s0Var, int i11, int i12, WeakReference weakReference) {
        this.k = s0Var;
        this.f33912h = i11;
        this.f33913i = i12;
        this.f33914j = weakReference;
    }

    @Override // l0.b
    public final void g(int i11) {
    }

    @Override // l0.b
    public final void h(Typeface typeface) {
        int i11;
        if (Build.VERSION.SDK_INT >= 28 && (i11 = this.f33912h) != -1) {
            typeface = r0.a(typeface, i11, (this.f33913i & 2) != 0);
        }
        s0 s0Var = this.k;
        if (s0Var.f33972m) {
            s0Var.f33971l = typeface;
            TextView textView = (TextView) this.f33914j.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new hb.a(textView, typeface, s0Var.f33970j));
                    return;
                }
                textView.setTypeface(typeface, s0Var.f33970j);
            }
        }
    }
}
