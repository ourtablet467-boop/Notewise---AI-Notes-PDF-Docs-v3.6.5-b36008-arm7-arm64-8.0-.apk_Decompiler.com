package rm;

import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f38326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f38327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f38328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f38329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f38330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o f38331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final o f38332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final o f38333i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ o[] f38334j;

    /* JADX INFO: Fake field, exist only in values array */
    o EF1;

    static {
        o oVar = new o("NOT_SPECIFIED", 0);
        o oVar2 = new o("DOWNLOAD_ADDED", 1);
        f38326b = oVar2;
        o oVar3 = new o("DOWNLOAD_QUEUED", 2);
        f38327c = oVar3;
        o oVar4 = new o("DOWNLOAD_STARTED", 3);
        f38328d = oVar4;
        o oVar5 = new o("DOWNLOAD_WAITING_ON_NETWORK", 4);
        f38329e = oVar5;
        o oVar6 = new o("DOWNLOAD_PROGRESS_CHANGED", 5);
        f38330f = oVar6;
        o oVar7 = new o("DOWNLOAD_COMPLETED", 6);
        f38331g = oVar7;
        o oVar8 = new o("DOWNLOAD_ERROR", 7);
        f38332h = oVar8;
        o oVar9 = new o("DOWNLOAD_PAUSED", 8);
        o oVar10 = new o("DOWNLOAD_RESUMED", 9);
        o oVar11 = new o("DOWNLOAD_CANCELLED", 10);
        o oVar12 = new o("DOWNLOAD_REMOVED", 11);
        o oVar13 = new o("DOWNLOAD_DELETED", 12);
        o oVar14 = new o("DOWNLOAD_BLOCK_UPDATED", 13);
        f38333i = oVar14;
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4, oVar5, oVar6, oVar7, oVar8, oVar9, oVar10, oVar11, oVar12, oVar13, oVar14, new o("OBSERVER_ATTACHED", 14), new o("REPORTING", 15)};
        f38334j = oVarArr;
        sa.a(oVarArr);
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f38334j.clone();
    }
}
