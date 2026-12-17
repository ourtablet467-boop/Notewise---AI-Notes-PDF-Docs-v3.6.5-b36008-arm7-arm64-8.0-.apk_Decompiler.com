package wf;

import bg.f;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import dg.p;
import dg.r;
import dg.t;
import dg.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.internal.url._UrlKt;
import ud.mSe.SRcMOMBVE;
import yf.g;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends sf.d implements zf.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final vf.a f44260i = vf.a.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f44261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GaugeManager f44262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f44263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f44264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WeakReference f44265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f44266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f44267h;

    /* JADX WARN: Illegal instructions before constructor call */
    public e(f fVar) {
        sf.c cVarA = sf.c.a();
        GaugeManager gaugeManager = GaugeManager.getInstance();
        super(cVarA);
        this.f44264e = t.R();
        this.f44265f = new WeakReference(this);
        this.f44263d = fVar;
        this.f44262c = gaugeManager;
        this.f44261b = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }

    @Override // zf.b
    public final void a(zf.a aVar) {
        if (aVar == null) {
            f44260i.f();
            return;
        }
        p pVar = this.f44264e;
        if (!pVar.n() || pVar.p()) {
            return;
        }
        this.f44261b.add(aVar);
    }

    public final void b() {
        List listUnmodifiableList;
        SessionManager.getInstance().unregisterForSessionUpdates(this.f44265f);
        unregisterForAppState();
        synchronized (this.f44261b) {
            try {
                ArrayList arrayList = new ArrayList();
                for (zf.a aVar : this.f44261b) {
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        z[] zVarArrB = zf.a.b(listUnmodifiableList);
        if (zVarArrB != null) {
            this.f44264e.j(Arrays.asList(zVarArrB));
        }
        t tVar = (t) this.f44264e.m19build();
        String str = this.f44266g;
        if (str == null) {
            Pattern pattern = g.f46352a;
        } else if (g.f46352a.matcher(str).matches()) {
            f44260i.a();
            return;
        }
        if (this.f44267h) {
            return;
        }
        f fVar = this.f44263d;
        fVar.f3209j.execute(new a30.b(fVar, tVar, getAppState(), 8));
        this.f44267h = true;
    }

    public final void c(String str) {
        r rVar;
        if (str != null) {
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            switch (upperCase) {
                case "OPTIONS":
                    rVar = r.OPTIONS;
                    break;
                case "GET":
                    rVar = r.GET;
                    break;
                case "PUT":
                    rVar = r.PUT;
                    break;
                case "HEAD":
                    rVar = r.HEAD;
                    break;
                case "POST":
                    rVar = r.POST;
                    break;
                case "PATCH":
                    rVar = r.PATCH;
                    break;
                case "TRACE":
                    rVar = r.TRACE;
                    break;
                case "CONNECT":
                    rVar = r.CONNECT;
                    break;
                case "DELETE":
                    rVar = r.DELETE;
                    break;
                default:
                    rVar = r.HTTP_METHOD_UNKNOWN;
                    break;
            }
            this.f44264e.r(rVar);
        }
    }

    public final void d(int i11) {
        this.f44264e.s(i11);
    }

    public final void e(long j11) {
        this.f44264e.u(j11);
    }

    public final void f(long j11) {
        zf.a aVarPerfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f44265f);
        this.f44264e.q(j11);
        a(aVarPerfSession);
        if (aVarPerfSession.f47961d) {
            this.f44262c.collectGaugeMetricOnce(aVarPerfSession.f47960c);
        }
    }

    public final void g(String str) {
        p pVar = this.f44264e;
        if (str == null) {
            pVar.l();
            return;
        }
        if (str.length() <= 128) {
            for (int i11 = 0; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (cCharAt > 31 && cCharAt <= 127) {
                }
            }
            pVar.v(str);
            return;
        }
        "The content type of the response is not a valid content-type:".concat(str);
        f44260i.f();
    }

    public final void h(long j11) {
        this.f44264e.w(j11);
    }

    public final void i(long j11) {
        this.f44264e.y(j11);
        if (SessionManager.getInstance().perfSession().f47961d) {
            this.f44262c.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().f47960c);
        }
    }

    public final void j(String str) {
        HttpUrl httpUrlB;
        int iLastIndexOf;
        if (str != null) {
            HttpUrl.f32686j.getClass();
            String str2 = SRcMOMBVE.KdCtEzWgsBz;
            Intrinsics.checkNotNullParameter(str, str2);
            HttpUrl httpUrlB2 = null;
            try {
                httpUrlB = HttpUrl.Companion.b(str);
            } catch (IllegalArgumentException unused) {
                httpUrlB = null;
            }
            if (httpUrlB != null) {
                HttpUrl.Builder builderF = httpUrlB.f();
                Intrinsics.checkNotNullParameter("", "username");
                builderF.f32697b = _UrlKt.a("", 0, 0, 123, " \"':;<=>@[]^`{}|/\\?#");
                Intrinsics.checkNotNullParameter("", "password");
                builderF.f32698c = _UrlKt.a("", 0, 0, 123, " \"':;<=>@[]^`{}|/\\?#");
                builderF.f32702g = null;
                builderF.f32703h = null;
                str = builderF.toString();
            }
            if (str.length() > 2000) {
                if (str.charAt(2000) == '/') {
                    str = str.substring(0, 2000);
                } else {
                    Intrinsics.checkNotNullParameter(str, str2);
                    try {
                        httpUrlB2 = HttpUrl.Companion.b(str);
                    } catch (IllegalArgumentException unused2) {
                    }
                    str = (httpUrlB2 != null && httpUrlB2.b().lastIndexOf(47) >= 0 && (iLastIndexOf = str.lastIndexOf(47, 1999)) >= 0) ? str.substring(0, iLastIndexOf) : str.substring(0, 2000);
                }
            }
            this.f44264e.A(str);
        }
    }
}
