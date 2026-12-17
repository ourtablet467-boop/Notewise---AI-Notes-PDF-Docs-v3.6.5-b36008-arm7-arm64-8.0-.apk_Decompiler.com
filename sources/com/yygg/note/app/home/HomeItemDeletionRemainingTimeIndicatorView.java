package com.yygg.note.app.home;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.yygg.note.app.R;
import java.util.concurrent.TimeUnit;
import lo.x;
import na.nc;
import op.e;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class HomeItemDeletionRemainingTimeIndicatorView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f14983b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public HomeItemDeletionRemainingTimeIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_home_item_deletion_remaining_time_indicator, (ViewGroup) this, false);
        addView(viewInflate);
        if (viewInflate == null) {
            throw new NullPointerException("rootView");
        }
        this.f14983b = new x((TextView) viewInflate);
    }

    public void setup(e eVar) {
        long jH = eVar.h();
        x xVar = this.f14983b;
        if (jH <= 0) {
            xVar.f28081a.setVisibility(8);
            return;
        }
        int days = (int) TimeUnit.MILLISECONDS.toDays(Math.max(0L, eVar.h() - System.currentTimeMillis()));
        if (days <= 0) {
            xVar.f28081a.setText(R.string.today);
        } else {
            xVar.f28081a.setText(getResources().getQuantityString(R.plurals.days, days, Integer.valueOf(days)));
        }
        if (days <= 3) {
            TextView textView = xVar.f28081a;
            textView.setTextColor(nc.d(textView, R.attr.colorError));
        } else {
            TextView textView2 = xVar.f28081a;
            textView2.setTextColor(nc.d(textView2, R.attr.colorPrimary));
        }
    }
}
