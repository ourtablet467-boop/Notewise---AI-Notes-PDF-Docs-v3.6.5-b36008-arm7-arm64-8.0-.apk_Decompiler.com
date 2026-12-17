package ko;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.ArrayList;
import java.util.Set;
import na.gb;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f26635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Set f26636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f26637f;

    public /* synthetic */ v(String str, long j11, h2 h2Var, int i11, int i12) {
        this.f26633b = i12;
        this.f26634c = str;
        this.f26635d = j11;
        this.f26636e = h2Var;
        this.f26637f = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // d50.a
    public final Object invoke(Object obj) throws Exception {
        switch (this.f26633b) {
            case 0:
                long j11 = this.f26635d;
                int i11 = this.f26637f;
                p5.c cVarP0 = ((p5.a) obj).P0(this.f26634c);
                try {
                    cVarP0.c(1, j11);
                    Set<String> set = this.f26636e;
                    if (set == null) {
                        cVarP0.g(2);
                    } else {
                        int i12 = 2;
                        for (String str : set) {
                            if (str == null) {
                                cVarP0.g(i12);
                            } else {
                                cVarP0.a0(i12, str);
                            }
                            i12++;
                        }
                    }
                    cVarP0.c(i11 + 2, 5);
                    int iC = gb.c(cVarP0, "noteId");
                    int iC2 = gb.c(cVarP0, com.onesignal.inAppMessages.internal.g.PAGE_ID);
                    int iC3 = gb.c(cVarP0, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                    int iC4 = gb.c(cVarP0, "enqueueTimestamp");
                    ArrayList arrayList = new ArrayList();
                    while (cVarP0.H0()) {
                        String strP0 = null;
                        String strP1 = cVarP0.isNull(iC) ? null : cVarP0.p0(iC);
                        if (!cVarP0.isNull(iC2)) {
                            strP0 = cVarP0.p0(iC2);
                        }
                        arrayList.add(new eo.g(cVarP0.getLong(iC4), strP1, strP0, px.d.a((int) cVarP0.getLong(iC3))));
                        break;
                    }
                    cVarP0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    cVarP0.close();
                    throw th2;
                }
            default:
                long j12 = this.f26635d;
                int i13 = this.f26637f;
                p5.c cVarP1 = ((p5.a) obj).P0(this.f26634c);
                try {
                    cVarP1.c(1, j12);
                    Set<String> set2 = this.f26636e;
                    if (set2 == null) {
                        cVarP1.g(2);
                    } else {
                        int i14 = 2;
                        for (String str2 : set2) {
                            if (str2 == null) {
                                cVarP1.g(i14);
                            } else {
                                cVarP1.a0(i14, str2);
                            }
                            i14++;
                        }
                    }
                    cVarP1.c(i13 + 2, 5);
                    int iC5 = gb.c(cVarP1, com.onesignal.inAppMessages.internal.g.PAGE_ID);
                    int iC6 = gb.c(cVarP1, "noteId");
                    int iC7 = gb.c(cVarP1, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                    int iC8 = gb.c(cVarP1, "enqueueTimestamp");
                    ArrayList arrayList2 = new ArrayList();
                    while (cVarP1.H0()) {
                        String strP2 = null;
                        String strP3 = cVarP1.isNull(iC5) ? null : cVarP1.p0(iC5);
                        if (!cVarP1.isNull(iC6)) {
                            strP2 = cVarP1.p0(iC6);
                        }
                        arrayList2.add(new eo.k(cVarP1.getLong(iC8), strP3, strP2, px.d.a((int) cVarP1.getLong(iC7))));
                        break;
                    }
                    cVarP1.close();
                    return arrayList2;
                } catch (Throwable th3) {
                    cVarP1.close();
                    throw th3;
                }
        }
    }
}
