package com.yygg.note.app.shared.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.yygg.note.app.R;
import lo.w;
import oa.hd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class GeneralErrorView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f15475b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public GeneralErrorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_general_error, (ViewGroup) this, false);
        addView(viewInflate);
        int i11 = R.id.error_icon_view;
        if (((ImageView) hd.a(viewInflate, R.id.error_icon_view)) != null) {
            i11 = R.id.error_text_view;
            TextView textView = (TextView) hd.a(viewInflate, R.id.error_text_view);
            if (textView != null) {
                this.f15475b = new w((LinearLayout) viewInflate, textView);
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }

    public void setText(String str) {
        this.f15475b.f28080a.setText(str);
    }
}
