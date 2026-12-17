package re;

import kv.zBv.URuwyANFoMYWXf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f38092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f38093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f38094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f[] f38095e;

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f38095e.clone();
    }

    static {
        f fVar = new f("ADDED", 0);
        f38092b = fVar;
        f fVar2 = new f("MODIFIED", 1);
        f38093c = fVar2;
        f fVar3 = new f(URuwyANFoMYWXf.qvMegarrArgROu, 2);
        f38094d = fVar3;
        f38095e = new f[]{fVar, fVar2, fVar3};
    }
}
