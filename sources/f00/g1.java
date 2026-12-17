package f00;

import gt.ZllD.AZrwAcPg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g1 f18775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g1 f18776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ g1[] f18777d;

    public static g1 valueOf(String str) {
        return (g1) Enum.valueOf(g1.class, str);
    }

    public static g1[] values() {
        return (g1[]) f18777d.clone();
    }

    static {
        g1 g1Var = new g1(AZrwAcPg.GzSONWFAlaE, 0);
        f18775b = g1Var;
        g1 g1Var2 = new g1("INTEGRITY", 1);
        g1 g1Var3 = new g1("PRIVACY_AND_INTEGRITY", 2);
        f18776c = g1Var3;
        f18777d = new g1[]{g1Var, g1Var2, g1Var3};
    }
}
