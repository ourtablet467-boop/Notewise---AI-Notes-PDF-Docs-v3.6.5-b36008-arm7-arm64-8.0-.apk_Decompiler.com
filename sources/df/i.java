package df;

import android.util.SparseArray;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import ka.u;
import oa.sa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f16914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f16915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f16916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f16917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f16918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f16919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f16920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f16921i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f16922j;
    public static final i k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i f16923l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i f16924m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i f16925n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final i f16926o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ i[] f16927p;

    static {
        i iVar = new i("OK", 0);
        f16915c = iVar;
        i iVar2 = new i("CANCELLED", 1);
        f16916d = iVar2;
        i iVar3 = new i(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2);
        f16917e = iVar3;
        i iVar4 = new i("INVALID_ARGUMENT", 3);
        f16918f = iVar4;
        i iVar5 = new i("DEADLINE_EXCEEDED", 4);
        f16919g = iVar5;
        i iVar6 = new i("NOT_FOUND", 5);
        f16920h = iVar6;
        i iVar7 = new i("ALREADY_EXISTS", 6);
        i iVar8 = new i("PERMISSION_DENIED", 7);
        f16921i = iVar8;
        i iVar9 = new i("RESOURCE_EXHAUSTED", 8);
        f16922j = iVar9;
        i iVar10 = new i("FAILED_PRECONDITION", 9);
        i iVar11 = new i("ABORTED", 10);
        k = iVar11;
        i iVar12 = new i("OUT_OF_RANGE", 11);
        i iVar13 = new i("UNIMPLEMENTED", 12);
        f16923l = iVar13;
        i iVar14 = new i("INTERNAL", 13);
        f16924m = iVar14;
        i iVar15 = new i("UNAVAILABLE", 14);
        f16925n = iVar15;
        i iVar16 = new i("DATA_LOSS", 15);
        i iVar17 = new i("UNAUTHENTICATED", 16);
        f16926o = iVar17;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, iVar10, iVar11, iVar12, iVar13, iVar14, iVar15, iVar16, iVar17};
        f16927p = iVarArr;
        sa.a(iVarArr);
        f16914b = new u(8, false);
        SparseArray sparseArray = new SparseArray();
        for (i iVar18 : values()) {
            i iVar19 = (i) sparseArray.get(iVar18.ordinal());
            if (iVar19 != null) {
                throw new IllegalStateException(("Code value duplication between " + iVar19 + '&' + iVar18.name()).toString());
            }
            sparseArray.put(iVar18.ordinal(), iVar18);
        }
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f16927p.clone();
    }
}
