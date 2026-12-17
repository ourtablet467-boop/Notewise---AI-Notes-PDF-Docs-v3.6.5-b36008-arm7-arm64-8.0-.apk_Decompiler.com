package jc;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f24978b;

    public /* synthetic */ a(n nVar, int i11) {
        this.f24977a = i11;
        this.f24978b = nVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z5) {
        switch (this.f24977a) {
            case 0:
                d dVar = (d) this.f24978b;
                dVar.s(dVar.t());
                break;
            default:
                j jVar = (j) this.f24978b;
                jVar.f25003l = z5;
                jVar.p();
                if (!z5) {
                    jVar.s(false);
                    jVar.f25004m = false;
                }
                break;
        }
    }
}
