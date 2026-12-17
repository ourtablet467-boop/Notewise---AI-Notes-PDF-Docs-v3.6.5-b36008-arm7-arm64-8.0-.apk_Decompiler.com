package h5;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f21930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f21931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f21932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ p[] f21933e;

    static {
        p pVar = new p("NO_OP", 0);
        f21930b = pVar;
        p pVar2 = new p("ADD", 1);
        f21931c = pVar2;
        p pVar3 = new p("REMOVE", 2);
        f21932d = pVar3;
        p[] pVarArr = {pVar, pVar2, pVar3};
        f21933e = pVarArr;
        sa.a(pVarArr);
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f21933e.clone();
    }
}
