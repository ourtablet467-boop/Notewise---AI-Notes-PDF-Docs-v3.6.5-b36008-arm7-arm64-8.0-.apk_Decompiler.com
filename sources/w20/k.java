package w20;

import java.util.concurrent.ConcurrentHashMap;
import oa.oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends oa {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f43808d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f43810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f43811c;

    public k(j jVar) {
        String str = jVar.f43806b;
        this.f43810b = null;
        this.f43809a = str;
        this.f43811c = jVar;
    }
}
