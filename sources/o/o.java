package o;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends FrameLayout implements n.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CollapsibleActionView f31225b;

    /* JADX WARN: Multi-variable type inference failed */
    public o(View view) {
        super(view.getContext());
        this.f31225b = (CollapsibleActionView) view;
        addView(view);
    }
}
