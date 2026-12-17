package jc;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s extends ArrayAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f25070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f25071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f25072c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, Context context, int i11, String[] strArr) {
        super(context, i11, strArr);
        this.f25072c = tVar;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        t tVar = this.f25072c;
        ColorStateList colorStateList2 = tVar.f25079m;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f25071b = colorStateList;
        if (tVar.f25078l != 0 && tVar.f25079m != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{m0.a.e(tVar.f25079m.getColorForState(iArr3, 0), tVar.f25078l), m0.a.e(tVar.f25079m.getColorForState(iArr2, 0), tVar.f25078l), tVar.f25078l});
        }
        this.f25070a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i11, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i11, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            t tVar = this.f25072c;
            Drawable rippleDrawable = null;
            if (tVar.getText().toString().contentEquals(textView.getText()) && tVar.f25078l != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(tVar.f25078l);
                if (this.f25071b != null) {
                    colorDrawable.setTintList(this.f25070a);
                    rippleDrawable = new RippleDrawable(this.f25071b, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            textView.setBackground(rippleDrawable);
        }
        return view2;
    }
}
