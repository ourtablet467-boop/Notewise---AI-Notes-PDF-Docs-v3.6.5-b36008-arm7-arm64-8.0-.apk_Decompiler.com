package cg;

import com.google.firebase.perf.metrics.Trace;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final vf.a f4275a = vf.a.d();

    public static void a(Trace trace, wf.d dVar) {
        int i11 = dVar.f44257a;
        int i12 = dVar.f44259c;
        int i13 = dVar.f44258b;
        if (i11 > 0) {
            trace.putMetric("_fr_tot", i11);
        }
        if (i13 > 0) {
            trace.putMetric("_fr_slo", i13);
        }
        if (i12 > 0) {
            trace.putMetric("_fr_fzn", i12);
        }
        String str = trace.f9636e;
        f4275a.a();
    }
}
