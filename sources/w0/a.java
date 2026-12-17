package w0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f43714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f43715d;

    public a(int i11, d dVar, int i12) {
        this.f43713b = i11;
        this.f43714c = dVar;
        this.f43715d = i12;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f43713b);
        this.f43714c.f43731a.performAction(this.f43715d, bundle);
    }
}
