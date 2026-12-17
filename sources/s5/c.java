package s5;

import jr.DA.SBbC;
import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f38923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f38924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f38925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f38926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f38927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c[] f38928g;

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f38928g.clone();
    }

    static {
        c cVar = new c("END", 0);
        f38923b = cVar;
        c cVar2 = new c("ROLLBACK", 1);
        f38924c = cVar2;
        c cVar3 = new c("BEGIN_EXCLUSIVE", 2);
        f38925d = cVar3;
        c cVar4 = new c(SBbC.ggrhWBRwk, 3);
        f38926e = cVar4;
        c cVar5 = new c("BEGIN_DEFERRED", 4);
        f38927f = cVar5;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5};
        f38928g = cVarArr;
        sa.a(cVarArr);
    }
}
