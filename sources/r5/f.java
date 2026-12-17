package r5;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f37692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f37693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f37694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f37695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f37696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f[] f37697g;

    static {
        f fVar = new f("ON_CONFIGURE", 0);
        f37692b = fVar;
        f fVar2 = new f("ON_CREATE", 1);
        f37693c = fVar2;
        f fVar3 = new f("ON_UPGRADE", 2);
        f37694d = fVar3;
        f fVar4 = new f("ON_DOWNGRADE", 3);
        f37695e = fVar4;
        f fVar5 = new f("ON_OPEN", 4);
        f37696f = fVar5;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4, fVar5};
        f37697g = fVarArr;
        sa.a(fVarArr);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f37697g.clone();
    }
}
