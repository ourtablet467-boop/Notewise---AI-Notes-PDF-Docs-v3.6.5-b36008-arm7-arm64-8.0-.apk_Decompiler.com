package ew;

import java.time.Duration;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f18596c;

    public /* synthetic */ d(m mVar, int i11) {
        this.f18595b = i11;
        this.f18596c = mVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f18595b;
        m mVar = this.f18596c;
        switch (i11) {
            case 0:
                mVar.J0.execute(new d(mVar, 1));
                break;
            default:
                Duration duration = m.T0;
                mVar.H0();
                break;
        }
    }
}
