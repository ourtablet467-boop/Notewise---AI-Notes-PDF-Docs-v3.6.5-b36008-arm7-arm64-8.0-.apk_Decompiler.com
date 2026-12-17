package f00;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Logger f18737d = Logger.getLogger(b0.class.getName());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b0 f18738e = new b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentSkipListMap f18739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f18740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f18741c;

    public b0() {
        new ConcurrentSkipListMap();
        this.f18739a = new ConcurrentSkipListMap();
        this.f18740b = new ConcurrentHashMap();
        this.f18741c = new ConcurrentHashMap();
        new ConcurrentHashMap();
    }
}
