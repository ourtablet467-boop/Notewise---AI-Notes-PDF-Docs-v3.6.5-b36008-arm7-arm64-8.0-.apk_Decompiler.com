package we;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f44227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f44228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f44229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f44230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o[] f44231f;

    static {
        o oVar = new o("LESS_THAN", 0);
        f44227b = oVar;
        o oVar2 = new o("EQUAL", 1);
        f44228c = oVar2;
        o oVar3 = new o("GREATER_THAN", 2);
        f44229d = oVar3;
        o oVar4 = new o("TYPE_MISMATCH", 3);
        f44230e = oVar4;
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4};
        f44231f = oVarArr;
        sa.a(oVarArr);
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f44231f.clone();
    }
}
