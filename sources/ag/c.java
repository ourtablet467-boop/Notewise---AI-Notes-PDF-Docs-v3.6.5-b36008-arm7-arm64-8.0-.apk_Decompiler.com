package ag;

import com.google.firebase.perf.session.gauges.GaugeManager;
import dg.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GaugeManager f374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f376e;

    public /* synthetic */ c(GaugeManager gaugeManager, String str, i iVar, int i11) {
        this.f373b = i11;
        this.f374c = gaugeManager;
        this.f375d = str;
        this.f376e = iVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f373b) {
            case 0:
                this.f374c.lambda$stopCollectingGauges$3(this.f375d, this.f376e);
                break;
            default:
                this.f374c.lambda$startCollectingGauges$2(this.f375d, this.f376e);
                break;
        }
    }
}
