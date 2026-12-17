package v1;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.internal.measurement.c4;
import com.google.android.gms.internal.measurement.e3;
import com.google.android.gms.internal.measurement.g3;
import com.google.android.gms.internal.measurement.t4;
import com.google.android.gms.internal.measurement.v4;
import com.google.android.gms.internal.measurement.z3;
import com.huawei.hms.network.embedded.m0;
import com.huawei.hms.network.embedded.x5;
import io.ably.lib.platform.Oq.tgIawRYiTG;
import java.util.HashMap;
import java.util.List;
import lo.z;
import va.u;
import va.y;
import z60.a2;
import z60.d2;
import z60.x1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements u, sd.e, wd.a, x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ b f41955c = new b(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b f41956d = new b(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ b f41957e = new b(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b f41958f = new b(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b f41959g = new b(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b f41960h = new b(7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ b f41961i = new b(8);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ b f41962j = new b(9);
    public static final /* synthetic */ b k = new b(10);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ b f41963l = new b(11);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ b f41964m = new b(12);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ b f41965n = new b(13);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ b f41966o = new b(14);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ b f41967p = new b(15);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ b f41968q = new b(16);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ b f41969r = new b(17);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f41970b;

    public /* synthetic */ b(int i11) {
        this.f41970b = i11;
    }

    public static final boolean a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // wd.a
    public void H(Bundle bundle) {
        Log.isLoggable("FirebaseCrashlytics", 3);
    }

    @Override // sd.e
    public Object f(z zVar) {
        return new yg.d(zVar.d(yg.h.class));
    }

    @Override // z60.x1
    public float g(a2 a2Var) {
        float f10;
        float fD;
        switch (this.f41970b) {
            case 22:
                HashMap map = d2.f47487d;
                f10 = 65536.0f;
                fD = a2Var.d();
                break;
            default:
                f10 = 1.0f;
                fD = a2Var.d();
                break;
        }
        return f10 / fD;
    }

    @Override // va.u
    public Object zza() {
        switch (this.f41970b) {
            case 2:
                List list = y.f42996a;
                e3.f6037c.get();
                return (Long) g3.f6102a.f(1, "measurement.app_uninstalled_additional_ad_id_cache_time", x5.g.f14170g).get();
            case 3:
                List list2 = y.f42996a;
                e3.f6037c.get();
                return Integer.valueOf((int) ((Long) g3.f6102a.f(72, "measurement.upload.max_public_events_per_day", 50000L).get()).longValue());
            case 4:
                List list3 = y.f42996a;
                e3.f6037c.get();
                return (String) g3.f6102a.h(45, "measurement.sgtm.upload.backoff_http_codes", "404,429,503,504").get();
            case 5:
                List list4 = y.f42996a;
                e3.f6037c.get();
                return Integer.valueOf((int) ((Long) g3.f6102a.f(47, "measurement.sgtm.upload.max_queued_batches", 5000L).get()).longValue());
            case 6:
                List list5 = y.f42996a;
                e3.f6037c.get();
                return (Long) g3.f6102a.f(63, "measurement.upload.backoff_period", 43200000L).get();
            case 7:
                List list6 = y.f42996a;
                e3.f6037c.get();
                return (Long) g3.f6102a.f(53, "measurement.upload.stale_data_deletion_interval", m0.f12788j).get();
            case 8:
                List list7 = y.f42996a;
                e3.f6037c.get();
                return (Long) g3.f6102a.f(15, "measurement.upload.google_signal_max_queue_time", 605000L).get();
            case 9:
                List list8 = y.f42996a;
                e3.f6037c.get();
                return (String) g3.f6102a.h(7, "measurement.config.url_authority", "app-measurement.com").get();
            case 10:
                List list9 = y.f42996a;
                e3.f6037c.get();
                return Integer.valueOf((int) ((Long) g3.f6102a.f(19, "measurement.upload.max_event_parameter_value_length", 500L).get()).longValue());
            case 11:
                List list10 = y.f42996a;
                e3.f6037c.get();
                return (String) g3.f6102a.h(60, "measurement.rb.attribution.uri_scheme", "https").get();
            case 12:
                List list11 = y.f42996a;
                e3.f6037c.get();
                return (String) g3.f6102a.h(59, "measurement.rb.attribution.query_parameters_to_remove", "").get();
            case 13:
                List list12 = y.f42996a;
                e3.f6037c.get();
                return (Boolean) g3.f6102a.a(2, "measurement.config.bundle_for_all_apps_on_backgrounded", true).get();
            case 14:
                List list13 = y.f42996a;
                return (Boolean) c4.f5980a.get();
            case 15:
                List list14 = y.f42996a;
                return (Boolean) z3.f6828b.get();
            case 16:
                List list15 = y.f42996a;
                t4.f6636c.get();
                return (Boolean) v4.f6706a.a(7, "measurement.rb.attribution.enable_trigger_redaction", true).get();
            default:
                List list16 = y.f42996a;
                e3.f6037c.get();
                return (Long) g3.f6102a.f(0, tgIawRYiTG.RfxcwcEelOztaoa, 10000L).get();
        }
    }
}
