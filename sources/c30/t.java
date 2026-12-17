package c30;

import bt.d0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t implements i10.q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f3998f = Logger.getLogger(t.class.getName());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f3999g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f4000h = Pattern.compile("([A-Za-z]){1}([A-Za-z0-9\\_\\-\\./]){0,254}");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i10.q f4001i = i10.h.f22892b.b("noop").mo276build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4002a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4003b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j30.b f4004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u20.a f4005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f4006e;

    public t(j30.b bVar, u20.a aVar, List list, d30.a aVar2) {
        this.f4005d = aVar;
        this.f4004c = bVar;
        this.f4006e = (Map) list.stream().collect(Collectors.toMap(Function.identity(), new d0(10)));
    }

    public static boolean e(String str) {
        if (str != null && f4000h.matcher(str).matches()) {
            return true;
        }
        Level level = Level.WARNING;
        Logger logger = f3998f;
        if (!logger.isLoggable(level)) {
            return false;
        }
        logger.log(level, df.f.l("Instrument name \"", str, "\" is invalid, returning noop instrument. Instrument names must consist of 255 or fewer characters including alphanumeric, _, ., -, /, and start with a letter."), (Throwable) new AssertionError());
        return false;
    }

    @Override // i10.q
    public final i10.p a(String str) {
        if (e(str)) {
            return f3999g ? new k(this, str, 1) : new o(this, str, 1);
        }
        return f4001i.a("noop");
    }

    @Override // i10.q
    public final i10.i b(String str) {
        if (e(str)) {
            return f3999g ? new e(this, str, 0) : new o(this, str, 0);
        }
        return f4001i.b("noop");
    }

    @Override // i10.q
    public final i10.k c(String str) {
        if (e(str)) {
            return f3999g ? new f(this, str) : new c7.c(this, str);
        }
        return f4001i.c("noop");
    }

    @Override // i10.q
    public final i10.m d(String str) {
        if (e(str)) {
            return f3999g ? new h(this, str) : new c7.d(this, str);
        }
        return f4001i.d("noop");
    }

    public final String toString() {
        return "SdkMeter{instrumentationScopeInfo=" + this.f4005d + "}";
    }
}
