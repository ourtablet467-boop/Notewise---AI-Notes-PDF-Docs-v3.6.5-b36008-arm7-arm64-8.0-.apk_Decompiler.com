package xf;

import android.content.Context;
import android.content.res.Resources;
import dg.r;
import dg.t;
import java.net.URI;
import la.c0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final vf.a f45246d = vf.a.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f45247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f45248c;

    public c(t tVar, Context context) {
        this.f45248c = context;
        this.f45247b = tVar;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x021e A[LOOP:0: B:34:0x00a0->B:145:0x021e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:150:0x0224 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    @Override // xf.e
    public final boolean a() {
        URI uriCreate;
        Resources resources;
        int identifier;
        String host;
        String[] strArr;
        int length;
        int i11;
        String host2;
        t tVar = this.f45247b;
        String strI = tVar.I();
        boolean zIsEmpty = strI == null ? true : strI.trim().isEmpty();
        vf.a aVar = f45246d;
        if (zIsEmpty) {
            aVar.f();
            return false;
        }
        String strI2 = tVar.I();
        r rVarA = null;
        if (strI2 != null) {
            try {
                uriCreate = URI.create(strI2);
            } catch (IllegalArgumentException | IllegalStateException e10) {
                aVar.g("getResultUrl throws exception %s", e10.getMessage());
                uriCreate = null;
            }
            if (uriCreate == null) {
                aVar.f();
                return false;
            }
            Context context = this.f45248c;
            resources = context.getResources();
            identifier = resources.getIdentifier("firebase_performance_whitelisted_domains", "array", context.getPackageName());
            if (identifier == 0) {
                vf.a.d().a();
                if (c0.f27281a == null) {
                    c0.f27281a = resources.getStringArray(identifier);
                }
                host = uriCreate.getHost();
                if (host == null) {
                    strArr = c0.f27281a;
                    length = strArr.length;
                    i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            uriCreate.toString();
                            aVar.f();
                            return false;
                        }
                        if (host.contains(strArr[i11])) {
                            break;
                        }
                        i11++;
                    }
                }
            }
            host2 = uriCreate.getHost();
            if (host2 != null || host2.trim().isEmpty() || host2.length() > 255) {
                aVar.f();
                return false;
            }
            String scheme = uriCreate.getScheme();
            if (scheme == null || (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme))) {
                aVar.f();
                return false;
            }
            if (uriCreate.getUserInfo() != null) {
                aVar.f();
                return false;
            }
            int port = uriCreate.getPort();
            if (port != -1 && port <= 0) {
                aVar.f();
                return false;
            }
            if (tVar.K()) {
                rVarA = tVar.A();
            }
            if (rVarA == null || rVarA == r.HTTP_METHOD_UNKNOWN) {
                tVar.A().toString();
                aVar.f();
                return false;
            }
            if (tVar.L() && tVar.B() <= 0) {
                aVar.f();
                return false;
            }
            if (tVar.M()) {
                if (!(tVar.D() >= 0)) {
                    aVar.f();
                    return false;
                }
            }
            if (tVar.N()) {
                if (!(tVar.E() >= 0)) {
                    aVar.f();
                    return false;
                }
            }
            if (!tVar.J() || tVar.y() <= 0) {
                aVar.f();
                return false;
            }
            if (tVar.O()) {
                if (!(tVar.F() >= 0)) {
                    aVar.f();
                    return false;
                }
            }
            if (tVar.Q()) {
                if (!(tVar.H() >= 0)) {
                    aVar.f();
                    return false;
                }
            }
            if (!tVar.P() || tVar.G() <= 0) {
                aVar.f();
                return false;
            }
            if (tVar.L()) {
                return true;
            }
            aVar.f();
            return false;
        }
        uriCreate = null;
        if (uriCreate == null) {
            aVar.f();
            return false;
        }
        Context context2 = this.f45248c;
        resources = context2.getResources();
        identifier = resources.getIdentifier("firebase_performance_whitelisted_domains", "array", context2.getPackageName());
        if (identifier == 0) {
            vf.a.d().a();
            if (c0.f27281a == null) {
                c0.f27281a = resources.getStringArray(identifier);
            }
            host = uriCreate.getHost();
            if (host == null) {
                strArr = c0.f27281a;
                length = strArr.length;
                i11 = 0;
                while (true) {
                    if (i11 < length) {
                        uriCreate.toString();
                        aVar.f();
                        return false;
                    }
                    if (host.contains(strArr[i11])) {
                        break;
                        break;
                    }
                    i11++;
                }
            }
        }
        host2 = uriCreate.getHost();
        if (host2 != null) {
        }
        aVar.f();
        return false;
    }
}
