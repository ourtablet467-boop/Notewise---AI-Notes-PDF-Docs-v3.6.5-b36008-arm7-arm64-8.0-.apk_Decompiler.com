package am;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ r[] f480d;

    /* JADX INFO: Fake field, exist only in values array */
    r EF0;

    static {
        r rVar = new r("NONE", 0);
        r rVar2 = new r("ELASTIC", 1);
        r rVar3 = new r("FADE", 2);
        f478b = rVar3;
        r rVar4 = new r("CIRCULAR", 3);
        f479c = rVar4;
        r[] rVarArr = {rVar, rVar2, rVar3, rVar4, new r("OVERSHOOT", 4)};
        f480d = rVarArr;
        sa.a(rVarArr);
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f480d.clone();
    }
}
