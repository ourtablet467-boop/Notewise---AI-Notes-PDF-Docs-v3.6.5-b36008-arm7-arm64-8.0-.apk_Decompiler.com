package l30;

import b10.c;
import b10.d;
import b10.e;
import java.util.Objects;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f27092c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f27094b;

    static {
        Logger logger = Logger.getLogger(a.class.getName());
        d dVar = d.f2069b;
        g10.d dVarA = g10.d.a(dVar, "service.name");
        g10.d dVarA2 = g10.d.a(dVar, "telemetry.sdk.language");
        g10.d dVarA3 = g10.d.a(dVar, "telemetry.sdk.name");
        g10.d dVarA4 = g10.d.a(dVar, "telemetry.sdk.version");
        a aVarA = a(b10.a.f2064e, null);
        a aVarA2 = a(e.a(dVarA, "unknown_service:java"), null);
        c cVar = new c(0);
        cVar.d(dVarA3, "opentelemetry");
        cVar.d(dVarA2, "java");
        cVar.d(dVarA4, "1.55.0");
        a aVarA3 = a(cVar.b(), null);
        String str = aVarA2.f27093a;
        String str2 = aVarA3.f27093a;
        if (aVarA3 != aVarA) {
            c cVar2 = new c(0);
            cVar2.f(aVarA2.f27094b);
            cVar2.f(aVarA3.f27094b);
            if (str2 == null) {
                aVarA2 = a(cVar2.b(), str);
            } else if (str == null) {
                aVarA2 = a(cVar2.b(), str2);
            } else if (str2.equals(str)) {
                aVarA2 = a(cVar2.b(), str);
            } else {
                logger.info("Attempting to merge Resources with different schemaUrls. The resulting Resource will have no schemaUrl assigned. Schema 1: " + str + " Schema 2: " + str2);
                aVarA2 = a(cVar2.b(), null);
            }
        }
        f27092c = aVarA2;
    }

    public a(e eVar, String str) {
        this.f27093a = str;
        if (eVar == null) {
            throw new NullPointerException("Null attributes");
        }
        this.f27094b = eVar;
    }

    public static a a(e eVar, String str) {
        Objects.requireNonNull(eVar, "attributes");
        eVar.forEach(new bs.e(1));
        return new a(eVar, str);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            String str = aVar.f27093a;
            String str2 = this.f27093a;
            if (str2 != null ? str2.equals(str) : str == null) {
                if (this.f27094b.equals(aVar.f27094b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f27093a;
        return (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f27094b.hashCode();
    }

    public final String toString() {
        return "Resource{schemaUrl=" + this.f27093a + ", attributes=" + this.f27094b + "}";
    }
}
