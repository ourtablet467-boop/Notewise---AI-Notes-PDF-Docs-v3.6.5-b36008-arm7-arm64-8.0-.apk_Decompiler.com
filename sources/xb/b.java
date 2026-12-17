package xb;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends FrameLayout implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f45111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f45112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f45113d;

    @Override // o.x
    public final void a(o.m mVar) {
        b();
    }

    public final void b() {
        setVisibility((!this.f45113d || (!this.f45111b && this.f45112c)) ? 8 : 0);
    }

    @Override // o.x
    public o.m getItemData() {
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i11, int i12, int i13, int i14) {
        super.onLayout(z5, i11, i12, i13, i14);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
    }

    public void setCheckable(boolean z5) {
    }

    public void setChecked(boolean z5) {
    }

    public void setDividersEnabled(boolean z5) {
        this.f45113d = z5;
        b();
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
    }

    @Override // xb.h
    public void setExpanded(boolean z5) {
        this.f45111b = z5;
        b();
    }

    public void setIcon(Drawable drawable) {
    }

    @Override // xb.h
    public void setOnlyShowWhenExpanded(boolean z5) {
        this.f45112c = z5;
        b();
    }

    public void setTitle(CharSequence charSequence) {
    }
}
