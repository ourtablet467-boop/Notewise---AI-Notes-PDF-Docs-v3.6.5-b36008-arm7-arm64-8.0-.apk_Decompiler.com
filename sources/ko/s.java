package ko;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import la.h8;
import na.gb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f26625d;

    public /* synthetic */ s(String str, Set set, int i11) {
        this.f26623b = i11;
        this.f26624c = str;
        this.f26625d = set;
    }

    @Override // d50.a
    public final Object invoke(Object obj) throws Exception {
        switch (this.f26623b) {
            case 0:
                p5.c cVarP0 = ((p5.a) obj).P0(this.f26624c);
                Set set = this.f26625d;
                int i11 = 1;
                try {
                    if (set == null) {
                        cVarP0.g(1);
                    } else {
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            cVarP0.c(i11, h8.b((px.b) it.next()));
                            i11++;
                        }
                    }
                    int iC = gb.c(cVarP0, "noteId");
                    int iC2 = gb.c(cVarP0, "operationType");
                    int iC3 = gb.c(cVarP0, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                    int iC4 = gb.c(cVarP0, "noteName");
                    int iC5 = gb.c(cVarP0, "enqueueTimestamp");
                    ArrayList arrayList = new ArrayList();
                    while (cVarP0.H0()) {
                        arrayList.add(new eo.f(cVarP0.isNull(iC) ? null : cVarP0.p0(iC), h8.a(Integer.valueOf((int) cVarP0.getLong(iC2))), px.d.a((int) cVarP0.getLong(iC3)), cVarP0.isNull(iC4) ? null : cVarP0.p0(iC4), cVarP0.getLong(iC5)));
                        break;
                    }
                    cVarP0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    cVarP0.close();
                    throw th2;
                }
            default:
                p5.c cVarP1 = ((p5.a) obj).P0(this.f26624c);
                Set<String> set2 = this.f26625d;
                int i12 = 1;
                try {
                    if (set2 == null) {
                        cVarP1.g(1);
                    } else {
                        for (String str : set2) {
                            if (str == null) {
                                cVarP1.g(i12);
                            } else {
                                cVarP1.a0(i12, str);
                            }
                            i12++;
                        }
                    }
                    int iC6 = gb.c(cVarP1, "noteId");
                    int iC7 = gb.c(cVarP1, com.onesignal.inAppMessages.internal.g.PAGE_ID);
                    int iC8 = gb.c(cVarP1, "lastSyncTimestamp");
                    int iC9 = gb.c(cVarP1, "maxTimestampOfSketchBlockFromLastSync");
                    int iC10 = gb.c(cVarP1, "maxTimestampOfSketchGroupFromLastSync");
                    ArrayList arrayList2 = new ArrayList();
                    while (cVarP1.H0()) {
                        arrayList2.add(new eo.i(cVarP1.isNull(iC6) ? null : cVarP1.p0(iC6), cVarP1.isNull(iC7) ? null : cVarP1.p0(iC7), cVarP1.getLong(iC8), cVarP1.getLong(iC9), cVarP1.getLong(iC10)));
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
