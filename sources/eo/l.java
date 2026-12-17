package eo;

import com.huawei.hms.mlsdk.objects.internal.client.GQfX.kcUYe;
import com.revenuecat.purchases.strings.TTnD.CqsJUZKtUNme;
import java.util.Locale;
import oa.bc;
import oq.TPLH.OKzW;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final px.c f18200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final px.d f18201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18202e;

    public l(String str, String str2, px.c cVar, px.d dVar, long j11) {
        this.f18198a = str;
        this.f18199b = str2;
        this.f18200c = cVar;
        this.f18201d = dVar;
        this.f18202e = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f18200c == lVar.f18200c && this.f18202e == lVar.f18202e && this.f18198a.equals(lVar.f18198a)) {
            return this.f18199b.equals(lVar.f18199b);
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f18202e) + ((this.f18200c.getNumber() + k2.a.T(this.f18198a.hashCode() * 31, 31, this.f18199b)) * 31);
    }

    public final String toString() {
        Locale.getDefault();
        String strH = bc.h(this.f18200c);
        String strI = bc.i(this.f18201d);
        return df.f.m(k2.a.Y(kcUYe.sTFowSLby, strH, CqsJUZKtUNme.aufQLrYnbcJ, strI, OKzW.JHjedbwULe), this.f18199b, ", page-", this.f18198a);
    }

    public l(String str, String str2) {
        this(str, str2, px.c.PAGE_WRITE_OPERATION_TYPE_UPSERT, px.d.QUEUE_ITEM_STATE_PENDING, System.currentTimeMillis());
    }
}
