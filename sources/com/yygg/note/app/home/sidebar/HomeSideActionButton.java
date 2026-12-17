package com.yygg.note.app.home.sidebar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.yygg.note.app.R;
import lo.n;
import na.nc;
import oa.hd;
import vm.z0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class HomeSideActionButton extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f15000b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public HomeSideActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_home_side_action_button, (ViewGroup) this, false);
        addView(viewInflate);
        int i11 = R.id.icon;
        ImageView imageView = (ImageView) hd.a(viewInflate, R.id.icon);
        if (imageView != null) {
            i11 = R.id.text;
            TextView textView = (TextView) hd.a(viewInflate, R.id.text);
            if (textView != null) {
                this.f15000b = new n((LinearLayout) viewInflate, imageView, textView);
                setup(attributeSet);
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void setup(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, z0.f43444m, 0, 0);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(2, 0);
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            int color2 = typedArrayObtainStyledAttributes.getColor(3, nc.d(this, R.attr.colorOnSurface));
            typedArrayObtainStyledAttributes.recycle();
            n nVar = this.f15000b;
            nVar.f27993a.setClipToOutline(true);
            nVar.f27994b.setImageResource(resourceId);
            nVar.f27995c.setText(resourceId2);
            nVar.f27993a.setBackgroundTintList(ColorStateList.valueOf(color));
            nVar.f27995c.setTextColor(color2);
            nVar.f27994b.setImageTintList(ColorStateList.valueOf(color2));
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f15000b.f27993a.setOnClickListener(onClickListener);
    }

    public void setText(int i11) {
        this.f15000b.f27995c.setText(i11);
    }
}
