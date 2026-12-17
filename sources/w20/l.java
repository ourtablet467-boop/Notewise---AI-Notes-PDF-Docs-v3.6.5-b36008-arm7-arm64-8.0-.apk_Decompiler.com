package w20;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TimeUnit f43812g = TimeUnit.MINUTES;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Logger f43813a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f43815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f43816d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeUnit f43818f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f43814b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f43817e = 1.0d;

    public l(Logger logger) {
        this.f43813a = logger;
        TimeUnit timeUnit = f43812g;
        this.f43818f = timeUnit;
        this.f43815c = new g(5.0d / timeUnit.toSeconds(1L), 5.0d);
        this.f43816d = new g(1.0d / timeUnit.toSeconds(1L), 1.0d);
    }

    public final void a(Level level, String str, Throwable th2) {
        Logger logger = this.f43813a;
        if (logger.isLoggable(level)) {
            AtomicBoolean atomicBoolean = this.f43814b;
            boolean z5 = atomicBoolean.get();
            g gVar = this.f43816d;
            if (z5) {
                if (gVar.a(1.0d)) {
                    if (th2 != null) {
                        logger.log(level, str, th2);
                        return;
                    } else {
                        logger.log(level, str);
                        return;
                    }
                }
                return;
            }
            if (this.f43815c.a(1.0d)) {
                if (th2 != null) {
                    logger.log(level, str, th2);
                    return;
                } else {
                    logger.log(level, str);
                    return;
                }
            }
            if (atomicBoolean.compareAndSet(false, true)) {
                double d11 = this.f43817e;
                gVar.a(d11);
                String string = this.f43818f.toString();
                Locale locale = Locale.ROOT;
                logger.log(level, String.format(locale, "Too many log messages detected. Will only log %.0f time(s) per %s from now on.", Double.valueOf(d11), df.f.h(1, 0, string.toLowerCase(locale))));
                if (th2 != null) {
                    logger.log(level, str, th2);
                } else {
                    logger.log(level, str);
                }
            }
        }
    }
}
