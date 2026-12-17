package fb;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19167c;

    public /* synthetic */ a(Object obj, int i11) {
        this.f19166b = i11;
        this.f19167c = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        switch (this.f19166b) {
            case 0:
                throw null;
            default:
                lc.a aVar = (lc.a) this.f19167c;
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                aVar.f27633s0 = iArr[0];
                view.getWindowVisibleDisplayFrame(aVar.f27627l0);
                return;
        }
    }
}
