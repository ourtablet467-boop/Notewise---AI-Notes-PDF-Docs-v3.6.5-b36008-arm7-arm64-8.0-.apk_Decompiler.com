package jy;

import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25351c;

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        int i13 = this.f25351c;
        if (i13 > 0) {
            super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(i13, 1073741824));
            return;
        }
        super.onMeasure(i11, i12);
        if (this.f25350b > 0) {
            int measuredHeight = getMeasuredHeight();
            int i14 = this.f25350b;
            if (measuredHeight > i14) {
                super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(i14, IntCompanionObject.MIN_VALUE));
            }
        }
    }

    public void setFixedHeight(int i11) {
        this.f25350b = -1;
        this.f25351c = i11;
        requestLayout();
    }

    public void setMaxHeight(int i11) {
        this.f25351c = -1;
        this.f25350b = i11;
        requestLayout();
    }
}
