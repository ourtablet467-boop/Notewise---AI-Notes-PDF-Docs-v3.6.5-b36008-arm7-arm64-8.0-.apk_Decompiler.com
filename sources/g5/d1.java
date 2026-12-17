package g5;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class d1 extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s1 f19971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f19972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19974e;

    public d1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19972c = new Rect();
        this.f19973d = true;
        this.f19974e = false;
    }

    public d1(int i11, int i12) {
        super(i11, i12);
        this.f19972c = new Rect();
        this.f19973d = true;
        this.f19974e = false;
    }

    public d1(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f19972c = new Rect();
        this.f19973d = true;
        this.f19974e = false;
    }

    public d1(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f19972c = new Rect();
        this.f19973d = true;
        this.f19974e = false;
    }

    public d1(d1 d1Var) {
        super((ViewGroup.LayoutParams) d1Var);
        this.f19972c = new Rect();
        this.f19973d = true;
        this.f19974e = false;
    }
}
