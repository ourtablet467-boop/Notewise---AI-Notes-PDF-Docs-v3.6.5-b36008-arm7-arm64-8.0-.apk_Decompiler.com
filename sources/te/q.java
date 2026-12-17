package te;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f40318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f40319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f40320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f40321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ q[] f40322f;

    static {
        q qVar = new q("COLLECTION", 0);
        f40318b = qVar;
        q qVar2 = new q("COLLECTION_GROUP", 1);
        f40319c = qVar2;
        q qVar3 = new q("DATABASE", 2);
        q qVar4 = new q("DOCUMENTS", 3);
        f40320d = qVar4;
        q qVar5 = new q(GrsBaseInfo.CountryCodeSource.UNKNOWN, 4);
        f40321e = qVar5;
        q[] qVarArr = {qVar, qVar2, qVar3, qVar4, qVar5};
        f40322f = qVarArr;
        sa.a(qVarArr);
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f40322f.clone();
    }
}
