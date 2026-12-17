package ko;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import cy.na;
import java.util.ArrayList;
import na.gb;
import uc.e5;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f26546d;

    public /* synthetic */ c(String str, h2 h2Var, int i11) {
        this.f26544b = i11;
        this.f26545c = str;
        this.f26546d = h2Var;
    }

    @Override // d50.a
    public final Object invoke(Object obj) throws Exception {
        px.a aVar;
        px.a aVar2;
        px.a aVar3;
        px.a aVar4;
        switch (this.f26544b) {
            case 0:
                p5.c cVarP0 = ((p5.a) obj).P0(this.f26545c);
                h2 h2Var = this.f26546d;
                try {
                    if (h2Var == null) {
                        cVarP0.g(1);
                    } else {
                        e5 it = h2Var.iterator();
                        int i11 = 1;
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            if (str == null) {
                                cVarP0.g(i11);
                            } else {
                                cVarP0.a0(i11, str);
                            }
                            i11++;
                        }
                    }
                    int iC = gb.c(cVarP0, "fileId");
                    int iC2 = gb.c(cVarP0, "noteId");
                    int iC3 = gb.c(cVarP0, "operationType");
                    int iC4 = gb.c(cVarP0, "fileType");
                    int iC5 = gb.c(cVarP0, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                    int iC6 = gb.c(cVarP0, "enqueueTimestamp");
                    ArrayList arrayList = new ArrayList();
                    while (cVarP0.H0()) {
                        String strP0 = cVarP0.isNull(iC) ? null : cVarP0.p0(iC);
                        String strP1 = cVarP0.isNull(iC2) ? null : cVarP0.p0(iC2);
                        int i12 = (int) cVarP0.getLong(iC3);
                        if (i12 == 0) {
                            aVar = px.a.FILE_SYNC_TYPE_UNKNOWN;
                        } else if (i12 != 1) {
                            if (i12 != 2) {
                                aVar2 = null;
                            } else {
                                aVar = px.a.FILE_SYNC_TYPE_UPLOAD;
                            }
                            arrayList.add(new eo.a(strP0, strP1, aVar2, na.a((int) cVarP0.getLong(iC4)), px.d.a((int) cVarP0.getLong(iC5)), cVarP0.getLong(iC6)));
                        } else {
                            aVar = px.a.FILE_SYNC_TYPE_DOWNLOAD;
                        }
                        aVar2 = aVar;
                        arrayList.add(new eo.a(strP0, strP1, aVar2, na.a((int) cVarP0.getLong(iC4)), px.d.a((int) cVarP0.getLong(iC5)), cVarP0.getLong(iC6)));
                        break;
                    }
                    cVarP0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    cVarP0.close();
                    throw th2;
                }
            default:
                px.a aVar5 = px.a.FILE_SYNC_TYPE_DOWNLOAD;
                p5.c cVarP1 = ((p5.a) obj).P0(this.f26545c);
                try {
                    cVarP1.c(1, aVar5.getNumber());
                    h2 h2Var2 = this.f26546d;
                    if (h2Var2 == null) {
                        cVarP1.g(2);
                    } else {
                        e5 it2 = h2Var2.iterator();
                        int i13 = 2;
                        while (it2.hasNext()) {
                            String str2 = (String) it2.next();
                            if (str2 == null) {
                                cVarP1.g(i13);
                            } else {
                                cVarP1.a0(i13, str2);
                            }
                            i13++;
                        }
                    }
                    int iC7 = gb.c(cVarP1, "fileId");
                    int iC8 = gb.c(cVarP1, "noteId");
                    int iC9 = gb.c(cVarP1, "operationType");
                    int iC10 = gb.c(cVarP1, "fileType");
                    int iC11 = gb.c(cVarP1, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                    int iC12 = gb.c(cVarP1, "enqueueTimestamp");
                    ArrayList arrayList2 = new ArrayList();
                    while (cVarP1.H0()) {
                        String strP2 = cVarP1.isNull(iC7) ? null : cVarP1.p0(iC7);
                        String strP3 = cVarP1.isNull(iC8) ? null : cVarP1.p0(iC8);
                        int i14 = (int) cVarP1.getLong(iC9);
                        if (i14 != 0) {
                            if (i14 == 1) {
                                aVar4 = aVar5;
                            } else if (i14 != 2) {
                                aVar4 = null;
                            } else {
                                aVar3 = px.a.FILE_SYNC_TYPE_UPLOAD;
                            }
                            arrayList2.add(new eo.a(strP2, strP3, aVar4, na.a((int) cVarP1.getLong(iC10)), px.d.a((int) cVarP1.getLong(iC11)), cVarP1.getLong(iC12)));
                        } else {
                            aVar3 = px.a.FILE_SYNC_TYPE_UNKNOWN;
                        }
                        aVar4 = aVar3;
                        arrayList2.add(new eo.a(strP2, strP3, aVar4, na.a((int) cVarP1.getLong(iC10)), px.d.a((int) cVarP1.getLong(iC11)), cVarP1.getLong(iC12)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    cVarP1.close();
                }
        }
    }
}
