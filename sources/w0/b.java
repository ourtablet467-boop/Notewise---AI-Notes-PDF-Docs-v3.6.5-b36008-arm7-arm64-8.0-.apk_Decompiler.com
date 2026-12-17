package w0;

import android.graphics.Matrix;
import com.huawei.hms.network.embedded.b7;
import com.huawei.hms.network.embedded.m6;
import com.huawei.hms.network.embedded.p7;
import com.huawei.hms.network.embedded.r7;
import com.huawei.hms.network.embedded.t7;
import com.revenuecat.purchases.Purchases;
import io.realm.p;
import io.realm.p1;
import java.util.List;
import oa.vd;
import s3.NmQI.dkBqHxjtKjAwuU;
import w5.s;
import w5.t;
import w5.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements t, y.i, x3.g, b7, m6, p1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f43716b;

    public /* synthetic */ b(int i11) {
        this.f43716b = i11;
    }

    @Override // w5.t
    public void a(s sVar, u uVar, boolean z5) {
        switch (this.f43716b) {
            case 12:
                sVar.b(uVar);
                break;
            case 13:
                sVar.d(uVar);
                break;
            case 14:
                sVar.f(uVar);
                break;
            case 15:
                sVar.a();
                break;
            default:
                sVar.e();
                break;
        }
    }

    @Override // com.huawei.hms.network.embedded.m6
    public p7 b(t7 t7Var, r7 r7Var) {
        return m6.a(t7Var, r7Var);
    }

    @Override // x3.g
    public boolean d(int i11, int i12, int i13, int i14, int i15) {
        return false;
    }

    @Override // y.i
    public Object e(y.h hVar) {
        Purchases.getSharedInstance().logOut(new qn.g(hVar, 1));
        return null;
    }

    @Override // com.huawei.hms.network.embedded.b7
    public List lookup(String str) {
        return b7.a(str);
    }

    @Override // io.realm.p1
    public void c(p pVar) {
        switch (this.f43716b) {
            case 23:
                pVar.u("displayMatrix", vd.d(new Matrix()).toByteArray());
                break;
            case 24:
                pVar.u("displayMatrix", vd.d(new Matrix()).toByteArray());
                break;
            case 25:
                pVar.v(0, "zPos");
                break;
            case 26:
                pVar.w(pVar.o(dkBqHxjtKjAwuU.IGNgGAwHHnHTj), "lastUpdatedTimestamp");
                break;
            case 27:
                pVar.w(pVar.o("creationTimestamp"), "lastUpdatedTimestamp");
                break;
            case 28:
                if (!pVar.l("isRoot")) {
                    String strR = pVar.r("_id");
                    pVar.n("childFolderList").forEach(new at.f(strR, 6));
                    pVar.n("noteList").forEach(new at.f(strR, 7));
                }
                break;
            default:
                pVar.w(pVar.o("creationTimestamp"), "lastUpdatedTimestamp");
                break;
        }
    }
}
