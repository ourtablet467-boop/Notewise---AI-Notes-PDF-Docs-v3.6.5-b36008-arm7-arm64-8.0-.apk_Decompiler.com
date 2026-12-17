package p;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y2 implements f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Toolbar f34012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f34014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f34015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f34016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f34017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34018g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f34019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f34020i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f34021j;
    public Window.Callback k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f34022l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f34023m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f34024n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f34025o;

    public final void a(int i11) {
        View view;
        Toolbar toolbar = this.f34012a;
        int i12 = this.f34013b ^ i11;
        this.f34013b = i11;
        if (i12 != 0) {
            if ((i12 & 4) != 0) {
                if ((i11 & 4) != 0) {
                    b();
                }
                if ((this.f34013b & 4) != 0) {
                    Drawable drawable = this.f34017f;
                    if (drawable == null) {
                        drawable = this.f34025o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i12 & 3) != 0) {
                c();
            }
            if ((i12 & 8) != 0) {
                if ((i11 & 8) != 0) {
                    toolbar.setTitle(this.f34019h);
                    toolbar.setSubtitle(this.f34020i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i12 & 16) != 0 && (view = this.f34014c) != null) {
                if ((i11 & 16) != 0) {
                    toolbar.addView(view);
                    return;
                }
                toolbar.removeView(view);
            }
        }
    }

    public final void b() {
        Toolbar toolbar = this.f34012a;
        if ((this.f34013b & 4) != 0) {
            if (TextUtils.isEmpty(this.f34021j)) {
                toolbar.setNavigationContentDescription(this.f34024n);
                return;
            }
            toolbar.setNavigationContentDescription(this.f34021j);
        }
    }

    public final void c() {
        Drawable drawable;
        int i11 = this.f34013b;
        if ((i11 & 2) == 0) {
            drawable = null;
        } else if ((i11 & 1) == 0 || (drawable = this.f34016e) == null) {
            drawable = this.f34015d;
        }
        this.f34012a.setLogo(drawable);
    }
}
