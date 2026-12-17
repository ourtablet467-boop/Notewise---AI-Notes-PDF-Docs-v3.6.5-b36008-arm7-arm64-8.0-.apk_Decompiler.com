package k8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f26034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f26035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f26036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f26037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final q f26038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final q f26039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final q f26040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final q f26041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final q f26042j;
    public static final q k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ q[] f26043l;

    static {
        q qVar = new q("none", 0);
        f26034b = qVar;
        q qVar2 = new q("xMinYMin", 1);
        f26035c = qVar2;
        q qVar3 = new q("xMidYMin", 2);
        f26036d = qVar3;
        q qVar4 = new q("xMaxYMin", 3);
        f26037e = qVar4;
        q qVar5 = new q("xMinYMid", 4);
        f26038f = qVar5;
        q qVar6 = new q("xMidYMid", 5);
        f26039g = qVar6;
        q qVar7 = new q("xMaxYMid", 6);
        f26040h = qVar7;
        q qVar8 = new q("xMinYMax", 7);
        f26041i = qVar8;
        q qVar9 = new q("xMidYMax", 8);
        f26042j = qVar9;
        q qVar10 = new q("xMaxYMax", 9);
        k = qVar10;
        f26043l = new q[]{qVar, qVar2, qVar3, qVar4, qVar5, qVar6, qVar7, qVar8, qVar9, qVar10};
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f26043l.clone();
    }
}
