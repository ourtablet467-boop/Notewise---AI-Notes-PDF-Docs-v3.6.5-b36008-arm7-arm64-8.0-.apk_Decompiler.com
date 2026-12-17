package p6;

import com.huawei.hms.mlsdk.objects.internal.client.GQfX.kcUYe;
import kotlin.jvm.internal.Intrinsics;
import na.gb;
import o40.w;
import w70.kPhI.mpuninjbYrVp;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f34359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f34360d;

    public /* synthetic */ h(int i11, String str) {
        this.f34358b = 2;
        this.f34360d = i11;
        this.f34359c = str;
    }

    public /* synthetic */ h(String str, int i11, int i12) {
        this.f34358b = i12;
        this.f34359c = str;
        this.f34360d = i11;
    }

    @Override // d50.a
    public final Object invoke(Object obj) throws Exception {
        f fVar;
        switch (this.f34358b) {
            case 0:
                String str = this.f34359c;
                int i11 = this.f34360d;
                p5.a _connection = (p5.a) obj;
                Intrinsics.checkNotNullParameter(_connection, "_connection");
                p5.c cVarP0 = _connection.P0("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
                try {
                    cVarP0.a0(1, str);
                    cVarP0.c(2, i11);
                    int iC = gb.c(cVarP0, "work_spec_id");
                    int iC2 = gb.c(cVarP0, kcUYe.gDEfsqLpVZuY);
                    int iC3 = gb.c(cVarP0, "system_id");
                    if (cVarP0.H0()) {
                        fVar = new f(cVarP0.p0(iC), (int) cVarP0.getLong(iC2), (int) cVarP0.getLong(iC3));
                        break;
                    } else {
                        fVar = null;
                    }
                    return fVar;
                } finally {
                    cVarP0.close();
                }
            case 1:
                String str2 = this.f34359c;
                int i12 = this.f34360d;
                p5.a _connection2 = (p5.a) obj;
                Intrinsics.checkNotNullParameter(_connection2, "_connection");
                p5.c cVarP1 = _connection2.P0(mpuninjbYrVp.CcAnBngj);
                try {
                    cVarP1.a0(1, str2);
                    cVarP1.c(2, i12);
                    cVarP1.H0();
                } finally {
                    cVarP1.close();
                }
                break;
            default:
                int i13 = this.f34360d;
                String str3 = this.f34359c;
                p5.a _connection3 = (p5.a) obj;
                Intrinsics.checkNotNullParameter(_connection3, "_connection");
                p5.c cVarP2 = _connection3.P0("UPDATE workspec SET stop_reason=? WHERE id=?");
                try {
                    cVarP2.c(1, i13);
                    cVarP2.a0(2, str3);
                    cVarP2.H0();
                } finally {
                    cVarP2.close();
                }
                break;
        }
        return w.f31517a;
    }
}
