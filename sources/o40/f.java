package o40;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f31488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f31489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f[] f31490d;

    /* JADX INFO: Fake field, exist only in values array */
    f EF0;

    static {
        f fVar = new f("SYNCHRONIZED", 0);
        f fVar2 = new f("PUBLICATION", 1);
        f31488b = fVar2;
        f fVar3 = new f("NONE", 2);
        f31489c = fVar3;
        f[] fVarArr = {fVar, fVar2, fVar3};
        f31490d = fVarArr;
        sa.a(fVarArr);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f31490d.clone();
    }
}
