package com.yygg.note.app.note.toolbox.buttons;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.yygg.note.app.R;
import lo.b0;
import na.nc;
import oa.hd;
import vm.z0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class SketchIconVerticalButton extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f15210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15211c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public SketchIconVerticalButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_sketch_icon_vertical_button, (ViewGroup) this, false);
        addView(viewInflate);
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        int i11 = R.id.sketch_icon_vertical_button_icon_view;
        ImageView imageView = (ImageView) hd.a(viewInflate, R.id.sketch_icon_vertical_button_icon_view);
        if (imageView != null) {
            i11 = R.id.sketch_icon_vertical_button_text;
            TextView textView = (TextView) hd.a(viewInflate, R.id.sketch_icon_vertical_button_text);
            if (textView != null) {
                this.f15210b = new b0(linearLayout, linearLayout, imageView, textView);
                linearLayout.setClipToOutline(true);
                setupButton(attributeSet);
                setSelected(false);
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void setupButton(AttributeSet attributeSet) {
        b0 b0Var = this.f15210b;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, z0.B, 0, 0);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, getResources().getDimensionPixelSize(R.dimen.sketch_icon_vertical_button_size));
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
            int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, getResources().getDimensionPixelSize(R.dimen.sketch_icon_vertical_button_text_size));
            this.f15211c = typedArrayObtainStyledAttributes.getColor(2, nc.d(b0Var.f27829a, R.attr.colorPrimaryContainer));
            typedArrayObtainStyledAttributes.recycle();
            b0Var.f27831c.setImageResource(resourceId);
            ViewGroup.LayoutParams layoutParams = b0Var.f27831c.getLayoutParams();
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = dimensionPixelSize;
            b0Var.f27831c.setLayoutParams(layoutParams);
            b0Var.f27832d.setText(resourceId2);
            b0Var.f27832d.setTextSize(0, dimensionPixelSize2);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f15210b.f27830b.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setSelected(boolean z5) {
        b0 b0Var = this.f15210b;
        if (z5) {
            b0Var.f27830b.setBackgroundTintList(ColorStateList.valueOf(this.f15211c));
            int color = getContext().getColor(R.color.md_theme_onPrimaryContainer);
            b0Var.f27831c.setImageTintList(ColorStateList.valueOf(color));
            b0Var.f27832d.setTextColor(color);
        } else {
            b0Var.f27830b.setBackgroundTintList(ColorStateList.valueOf(getContext().getColor(R.color.transparent)));
            b0Var.f27831c.setImageTintList(ColorStateList.valueOf(nc.d(b0Var.f27829a, R.attr.colorOnSurface)));
            b0Var.f27832d.setTextColor(nc.d(b0Var.f27829a, R.attr.colorOnSurface));
        }
        invalidate();
    }
}
