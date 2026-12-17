package hb;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f22176a;

    public d(f fVar) {
        this.f22176a = fVar;
    }

    @Override // hb.b
    public final void b(View view) {
    }

    @Override // hb.b
    public final void c(View view, int i11) {
        if (i11 == 5) {
            this.f22176a.cancel();
        }
    }
}
