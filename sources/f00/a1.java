package f00;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a1 f18731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a1 f18732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a1 f18733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a1[] f18734e;

    static {
        a1 a1Var = new a1("UNARY", 0);
        f18731b = a1Var;
        a1 a1Var2 = new a1("CLIENT_STREAMING", 1);
        a1 a1Var3 = new a1("SERVER_STREAMING", 2);
        f18732c = a1Var3;
        a1 a1Var4 = new a1("BIDI_STREAMING", 3);
        f18733d = a1Var4;
        f18734e = new a1[]{a1Var, a1Var2, a1Var3, a1Var4, new a1(GrsBaseInfo.CountryCodeSource.UNKNOWN, 4)};
    }

    public static a1 valueOf(String str) {
        return (a1) Enum.valueOf(a1.class, str);
    }

    public static a1[] values() {
        return (a1[]) f18734e.clone();
    }
}
