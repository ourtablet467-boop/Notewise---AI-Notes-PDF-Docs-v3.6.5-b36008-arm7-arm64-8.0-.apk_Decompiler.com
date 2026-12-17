package ow;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f33600c;

    public /* synthetic */ c(View view, int i11) {
        this.f33599b = i11;
        this.f33600c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f33599b) {
            case 0:
                View view = this.f33600c;
                if (view.getAlpha() <= 0.01f) {
                    view.setVisibility(8);
                }
                break;
            case 1:
                View view2 = this.f33600c;
                ((InputMethodManager) view2.getContext().getSystemService(InputMethodManager.class)).showSoftInput(view2, 1);
                break;
            default:
                View view3 = this.f33600c;
                ((InputMethodManager) view3.getContext().getSystemService("input_method")).showSoftInput(view3, 0);
                break;
        }
    }
}
