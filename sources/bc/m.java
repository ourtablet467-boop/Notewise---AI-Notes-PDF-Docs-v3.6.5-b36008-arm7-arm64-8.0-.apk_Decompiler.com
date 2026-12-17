package bc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f2630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f2631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f2632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f2633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ m[] f2634f;

    static {
        m mVar = new m("HIDING", 0);
        f2630b = mVar;
        m mVar2 = new m("HIDDEN", 1);
        f2631c = mVar2;
        m mVar3 = new m("SHOWING", 2);
        f2632d = mVar3;
        m mVar4 = new m("SHOWN", 3);
        f2633e = mVar4;
        f2634f = new m[]{mVar, mVar2, mVar3, mVar4};
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f2634f.clone();
    }
}
