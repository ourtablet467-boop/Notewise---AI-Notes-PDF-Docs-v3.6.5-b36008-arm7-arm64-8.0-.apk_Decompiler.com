package s1;

import android.app.Dialog;
import android.view.View;
import na.ah;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t extends ah {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f38767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f38768c;

    public t(u uVar, x xVar) {
        this.f38768c = uVar;
        this.f38767b = xVar;
    }

    @Override // na.ah
    public final View b(int i11) {
        x xVar = this.f38767b;
        if (xVar.c()) {
            return xVar.b(i11);
        }
        Dialog dialog = this.f38768c.J0;
        if (dialog != null) {
            return dialog.findViewById(i11);
        }
        return null;
    }

    @Override // na.ah
    public final boolean c() {
        return this.f38767b.c() || this.f38768c.N0;
    }
}
