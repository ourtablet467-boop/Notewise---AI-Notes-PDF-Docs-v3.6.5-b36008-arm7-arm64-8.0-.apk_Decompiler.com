package i50;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ z[] f23052b;

    /* JADX INFO: Fake field, exist only in values array */
    z EF5;

    static {
        z[] zVarArr = {new z("PUBLIC", 0), new z("PROTECTED", 1), new z("INTERNAL", 2), new z("PRIVATE", 3)};
        f23052b = zVarArr;
        sa.a(zVarArr);
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f23052b.clone();
    }
}
