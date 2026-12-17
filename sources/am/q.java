package am;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ q[] f477d;

    /* JADX INFO: Fake field, exist only in values array */
    q EF0;

    static {
        q qVar = new q("START", 0);
        q qVar2 = new q("END", 1);
        q qVar3 = new q("TOP", 2);
        f475b = qVar3;
        q qVar4 = new q("BOTTOM", 3);
        f476c = qVar4;
        q[] qVarArr = {qVar, qVar2, qVar3, qVar4};
        f477d = qVarArr;
        sa.a(qVarArr);
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f477d.clone();
    }
}
