package com.yygg.note.app.shared.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yygg.note.app.R;
import lo.y;
import oa.hd;
import vm.z0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class CloseButton extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f15464b;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public CloseButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_close_button, (ViewGroup) this, false);
        addView(viewInflate);
        FrameLayout frameLayout = (FrameLayout) hd.a(viewInflate, R.id.background);
        if (frameLayout == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.background)));
        }
        FrameLayout frameLayout2 = (FrameLayout) viewInflate;
        this.f15464b = new y(frameLayout2, frameLayout);
        frameLayout.setClipToOutline(true);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, z0.f43438f, 0, 0);
        try {
            boolean z5 = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
            if (z5) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
                layoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.compact_button_size);
                layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.compact_button_size);
                frameLayout2.setLayoutParams(layoutParams);
            }
            frameLayout2.setClipToOutline(true);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f15464b.f28082a.setOnClickListener(onClickListener);
    }
}
