package s1;

import com.onesignal.inAppMessages.internal.prompt.impl.zGo.sFYok;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class r1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r1 f38756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r1 f38757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r1 f38758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ r1[] f38759e;

    public static r1 valueOf(String str) {
        return (r1) Enum.valueOf(r1.class, str);
    }

    public static r1[] values() {
        return (r1[]) f38759e.clone();
    }

    static {
        r1 r1Var = new r1("NONE", 0);
        f38756b = r1Var;
        r1 r1Var2 = new r1(sFYok.PKmNmEEgy, 1);
        f38757c = r1Var2;
        r1 r1Var3 = new r1("REMOVING", 2);
        f38758d = r1Var3;
        f38759e = new r1[]{r1Var, r1Var2, r1Var3};
    }
}
