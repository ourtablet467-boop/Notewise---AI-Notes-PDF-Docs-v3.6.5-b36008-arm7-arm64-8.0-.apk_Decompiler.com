package ve;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ie.b f43147b;

    public f(int i11, ie.b bVar) {
        this.f43146a = i11;
        this.f43147b = bVar;
    }

    public static f a(int i11, HashMap map) {
        ie.b bVarG = we.g.f44204a;
        for (Map.Entry entry : map.entrySet()) {
            bVarG = bVarG.g((we.h) entry.getKey(), ((t) entry.getValue()).f43231a);
        }
        return new f(i11, bVarG);
    }
}
