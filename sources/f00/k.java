package f00;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f18811b = new k(new i(2), i.f18781c);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f18812a = new ConcurrentHashMap();

    public k(j... jVarArr) {
        for (j jVar : jVarArr) {
            this.f18812a.put(jVar.e(), jVar);
        }
    }
}
