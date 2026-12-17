package h6;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f22115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f22116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f22117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f22118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o[] f22119f;

    static {
        o oVar = new o("REPLACE", 0);
        f22115b = oVar;
        o oVar2 = new o("KEEP", 1);
        f22116c = oVar2;
        o oVar3 = new o("APPEND", 2);
        f22117d = oVar3;
        o oVar4 = new o("APPEND_OR_REPLACE", 3);
        f22118e = oVar4;
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4};
        f22119f = oVarArr;
        sa.a(oVarArr);
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f22119f.clone();
    }
}
