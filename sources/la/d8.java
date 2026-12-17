package la;

import com.huawei.hms.network.base.util.HttpUtils;
import com.onesignal.common.threading.sag.isCTHrQmz;
import com.onesignal.inAppMessages.internal.prompt.impl.zGo.sFYok;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d8 {
    public static a30.f a(Map headers, String str, String apiBaseUrl, boolean z5) {
        o20.d dVar;
        SSLContext sSLContext;
        Intrinsics.checkNotNullParameter(headers, "extraHttpHeaders");
        String str2 = isCTHrQmz.HmpbaCOaAgHcu;
        Intrinsics.checkNotNullParameter(str, str2);
        Intrinsics.checkNotNullParameter(apiBaseUrl, "apiBaseUrl");
        Intrinsics.checkNotNullParameter(apiBaseUrl, "apiBaseUrl");
        Intrinsics.checkNotNullParameter(str, str2);
        String endpoint = apiBaseUrl + "sdk/log?app_id=" + str;
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        i20.f fVar = new i20.f();
        HashMap map = fVar.f22923e;
        map.put("User-Agent", "OTel-OTLP-Exporter-Java/1.55.0");
        for (Map.Entry entry : headers.entrySet()) {
            map.put((String) entry.getKey(), (String) entry.getValue());
        }
        Objects.requireNonNull(endpoint, "endpoint");
        try {
            URI uri = new URI(endpoint);
            if (uri.getScheme() == null || !(uri.getScheme().equals("http") || uri.getScheme().equals("https"))) {
                throw new IllegalArgumentException("Invalid endpoint, must start with http:// or https://: " + uri);
            }
            fVar.f22920b = uri.toString();
            Duration durationOfSeconds = Duration.ofSeconds(10L);
            Objects.requireNonNull(durationOfSeconds, "timeout");
            long nanos = durationOfSeconds.toNanos();
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            Objects.requireNonNull(timeUnit, "unit");
            g10.c.a("timeout must be non-negative", nanos >= 0);
            fVar.f22921c = nanos == 0 ? LongCompanionObject.MAX_VALUE : timeUnit.toNanos(nanos);
            Logger logger = i20.f.f22918l;
            i20.d dVar2 = new i20.d(fVar, 0);
            boolean zStartsWith = fVar.f22920b.startsWith(HttpUtils.HTTP_PREFIX);
            HashMap map2 = new HashMap();
            for (o20.d dVar3 : ServiceLoader.load(o20.d.class, (ClassLoader) fVar.k.f22690c)) {
                map2.put(dVar3.getClass().getName(), dVar3);
            }
            if (map2.isEmpty()) {
                throw new IllegalStateException("No HttpSenderProvider found on classpath. Please add dependency on opentelemetry-exporter-sender-okhttp or opentelemetry-exporter-sender-jdk");
            }
            if (map2.size() == 1) {
                dVar = (o20.d) map2.values().stream().findFirst().get();
            } else {
                String strB = g10.c.b("io.opentelemetry.exporter.internal.http.HttpSenderProvider", "");
                if (strB.isEmpty()) {
                    logger.log(Level.WARNING, "Multiple HttpSenderProvider found. Please include only one, or specify preference setting io.opentelemetry.exporter.internal.http.HttpSenderProvider to the FQCN of the preferred provider.");
                    dVar = (o20.d) map2.values().stream().findFirst().get();
                } else {
                    if (!map2.containsKey(strB)) {
                        throw new IllegalStateException("No HttpSenderProvider matched configured io.opentelemetry.exporter.internal.http.HttpSenderProvider: ".concat(strB));
                    }
                    dVar = (o20.d) map2.get(strB);
                }
            }
            String str3 = fVar.f22920b;
            long j11 = fVar.f22921c;
            vf.b bVar = fVar.f22925g;
            if (zStartsWith) {
                sSLContext = null;
            } else {
                bVar.getClass();
                try {
                    SSLContext sSLContext2 = SSLContext.getInstance("TLS");
                    sSLContext2.init(null, null, null);
                    sSLContext = sSLContext2;
                } catch (KeyManagementException | NoSuchAlgorithmException e10) {
                    throw new IllegalArgumentException(e10);
                }
            }
            if (!zStartsWith) {
                bVar.getClass();
            }
            if (str3 == null) {
                throw new NullPointerException("Null endpoint");
            }
            dVar.getClass();
            o20.c cVar = new o20.c(str3, j11, fVar.f22922d, dVar2, fVar.f22926h, sSLContext);
            logger.log(Level.FINE, "Using HttpSender: ".concat(o20.c.class.getName()));
            n20.a aVar = new n20.a(fVar, new i20.b(new w20.k(fVar.f22919a), cVar, fVar.f22927i, fVar.f22928j, fVar.f22920b));
            Intrinsics.checkNotNullExpressionValue(aVar, "build(...)");
            if (!z5) {
                return aVar;
            }
            Intrinsics.checkNotNullParameter(aVar, sFYok.VFdAuP);
            return new fl.a(aVar);
        } catch (URISyntaxException e11) {
            throw new IllegalArgumentException("Invalid endpoint, must be a URL: ".concat(endpoint), e11);
        }
    }
}
