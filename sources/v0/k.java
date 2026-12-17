package v0;

import com.google.android.gms.internal.measurement.b5;
import com.google.android.gms.internal.measurement.e3;
import com.google.android.gms.internal.measurement.g3;
import com.google.android.gms.internal.measurement.j3;
import com.google.android.gms.internal.measurement.k5;
import com.google.android.gms.internal.measurement.q4;
import com.google.android.gms.internal.measurement.s4;
import com.google.android.gms.internal.measurement.t3;
import com.google.android.gms.internal.measurement.t4;
import com.google.android.gms.internal.measurement.v4;
import com.google.android.gms.internal.measurement.w3;
import com.huawei.hms.network.embedded.sb;
import java.util.HashMap;
import java.util.List;
import z60.a2;
import z60.b2;
import z60.d2;
import z60.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class k implements va.u, sd.e, w20.e, x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ k f41840c = new k(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ k f41841d = new k(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ k f41842e = new k(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k f41843f = new k(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k f41844g = new k(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ k f41845h = new k(7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ k f41846i = new k(8);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ k f41847j = new k(9);
    public static final /* synthetic */ k k = new k(10);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ k f41848l = new k(11);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ k f41849m = new k(12);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ k f41850n = new k(13);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ k f41851o = new k(14);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ k f41852p = new k(15);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ k f41853q = new k(16);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ k f41854r = new k(17);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ k f41855s = new k(18);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f41856b;

    public /* synthetic */ k(int i11) {
        this.f41856b = i11;
    }

    public float a(float f10) {
        return 1.0f;
    }

    @Override // sd.e
    public Object f(lo.z zVar) {
        return new yg.h();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // z60.x1
    public float g(a2 a2Var) {
        switch (this.f41856b) {
            case 23:
                b2 b2Var = a2Var.f47438d;
                int i11 = a2Var.f47437c;
                ((z60.r) b2Var).getClass();
                float fM = z60.r.m(i11);
                HashMap map = d2.f47487d;
                return fM * 1.0f;
            default:
                HashMap map2 = d2.f47487d;
                return 2.8346457f / a2Var.d();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // va.u
    public Object zza() {
        switch (this.f41856b) {
            case 2:
                return new Boolean(((Boolean) w3.f6744a.get()).booleanValue());
            case 3:
                List list = va.y.f42996a;
                return (String) t3.f6635c.get();
            case 4:
                List list2 = va.y.f42996a;
                e3.f6037c.get();
                return (String) g3.f6102a.h(16, "measurement.sgtm.google_signal.url", "https://app-measurement.com/s/d").get();
            case 5:
                List list3 = va.y.f42996a;
                e3.f6037c.get();
                return (Long) g3.f6102a.f(43, "measurement.sgtm.batch.retry_max_wait", 21600000L).get();
            case 6:
                List list4 = va.y.f42996a;
                e3.f6037c.get();
                return (Long) g3.f6102a.f(40, "measurement.sgtm.batch.long_queuing_threshold", 240000L).get();
            case 7:
                List list5 = va.y.f42996a;
                e3.f6037c.get();
                return (Long) g3.f6102a.f(28, "measurement.upload.minimum_delay", 500L).get();
            case 8:
                List list6 = va.y.f42996a;
                e3.f6037c.get();
                return Integer.valueOf((int) ((Long) g3.f6102a.f(76, "measurement.upload.retry_count", 6L).get()).longValue());
            case 9:
                List list7 = va.y.f42996a;
                q4.f6532c.get();
                return (Boolean) s4.f6602a.a(0, "measurement.test.boolean_flag", false).get();
            case 10:
                List list8 = va.y.f42996a;
                e3.f6037c.get();
                return Integer.valueOf((int) ((Long) g3.f6102a.f(21, "measurement.experiment.max_ids", 50L).get()).longValue());
            case 11:
                List list9 = va.y.f42996a;
                e3.f6037c.get();
                return Integer.valueOf((int) ((Long) g3.f6102a.f(26, "measurement.rb.attribution.client.min_ad_services_version", 7L).get()).longValue());
            case 12:
                List list10 = va.y.f42996a;
                e3.f6037c.get();
                return (String) g3.f6102a.h(80, "measurement.rb.attribution.user_properties", "_npa,npa|_fot,fot").get();
            case 13:
                List list11 = va.y.f42996a;
                e3.f6037c.get();
                return Integer.valueOf((int) ((Long) g3.f6102a.f(25, "measurement.rb.attribution.max_trigger_uris_queried_at_once", 0L).get()).longValue());
            case 14:
                List list12 = va.y.f42996a;
                e3.f6037c.get();
                return Integer.valueOf((int) ((Long) g3.f6102a.f(66, "measurement.upload.max_bundle_size", sb.f13727a).get()).longValue());
            case 15:
                List list13 = va.y.f42996a;
                return Integer.valueOf((int) ((Long) j3.f6263a.get()).longValue());
            case 16:
                List list14 = va.y.f42996a;
                t4.f6636c.get();
                return (Boolean) v4.f6706a.a(1, "measurement.rb.attribution.client2", true).get();
            case 17:
                List list15 = va.y.f42996a;
                return (Boolean) b5.f5945a.get();
            default:
                return new Boolean(((Boolean) k5.f6299a.get()).booleanValue());
        }
    }
}
