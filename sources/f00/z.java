package f00;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f18903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f18904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f18905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ z[] f18906e;

    /* JADX INFO: Fake field, exist only in values array */
    z EF0;

    static {
        z zVar = new z("CT_UNKNOWN", 0);
        z zVar2 = new z("CT_INFO", 1);
        f18903b = zVar2;
        z zVar3 = new z("CT_WARNING", 2);
        f18904c = zVar3;
        z zVar4 = new z("CT_ERROR", 3);
        f18905d = zVar4;
        f18906e = new z[]{zVar, zVar2, zVar3, zVar4};
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f18906e.clone();
    }
}
