package ub;

import android.widget.ImageButton;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class u extends ImageButton {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41108b;

    public final void a(int i11, boolean z5) {
        super.setVisibility(i11);
        if (z5) {
            this.f41108b = i11;
        }
    }

    public final int getUserSetVisibility() {
        return this.f41108b;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i11) {
        a(i11, true);
    }
}
