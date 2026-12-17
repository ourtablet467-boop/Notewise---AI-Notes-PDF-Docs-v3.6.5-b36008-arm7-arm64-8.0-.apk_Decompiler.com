package ko;

import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import cy.ppZw.ESQJm;
import java.util.ArrayList;
import la.h8;
import na.gb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26604b;

    @Override // d50.a
    public final Object invoke(Object obj) throws Exception {
        switch (this.f26604b) {
            case 0:
                p5.c cVarP0 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMFirestoreOperationQueue WHERE state != 3");
                try {
                    return Integer.valueOf(cVarP0.H0() ? (int) cVarP0.getLong(0) : 0);
                } finally {
                    cVarP0.close();
                }
            case 1:
                p5.c cVarP1 = ((p5.a) obj).P0("DELETE FROM RMLocalOcrQueue");
                try {
                    cVarP1.H0();
                    cVarP1.close();
                } catch (Throwable th2) {
                    cVarP1.close();
                    throw th2;
                }
                break;
            case 2:
                p5.c cVarP2 = ((p5.a) obj).P0("DELETE FROM RMLocalOcrQueue WHERE state = 3");
                try {
                    cVarP2.H0();
                    cVarP2.close();
                } catch (Throwable th3) {
                    cVarP2.close();
                    throw th3;
                }
                break;
            case 3:
                p5.c cVarP3 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMLocalOcrQueue WHERE state != 3");
                try {
                    return Integer.valueOf(cVarP3.H0() ? (int) cVarP3.getLong(0) : 0);
                } finally {
                    cVarP3.close();
                }
            case 4:
                p5.c cVarP4 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMLocalOcrQueue");
                try {
                    return Integer.valueOf(cVarP4.H0() ? (int) cVarP4.getLong(0) : 0);
                } finally {
                    cVarP4.close();
                }
            case 5:
                p5.c cVarP5 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMLocalOcrQueue");
                try {
                    Integer numValueOf = null;
                    if (cVarP5.H0() && !cVarP5.isNull(0)) {
                        numValueOf = Integer.valueOf((int) cVarP5.getLong(0));
                        break;
                    }
                    return numValueOf;
                } finally {
                    cVarP5.close();
                }
            case 6:
                p5.c cVarP6 = ((p5.a) obj).P0("UPDATE RMLocalOcrQueue SET state = 1 WHERE state = 4");
                try {
                    cVarP6.H0();
                    cVarP6.close();
                } catch (Throwable th4) {
                    cVarP6.close();
                    throw th4;
                }
                break;
            case 7:
                p5.c cVarP7 = ((p5.a) obj).P0("UPDATE RMLocalOcrQueue SET state = 1 WHERE state = 2 OR state = 4");
                try {
                    cVarP7.H0();
                    cVarP7.close();
                } catch (Throwable th5) {
                    cVarP7.close();
                    throw th5;
                }
                break;
            case 8:
                p5.c cVarP8 = ((p5.a) obj).P0("DELETE FROM RMLocalOcrQueue WHERE state = 1 AND (pdfId IS NULL OR pdfPageNumber IS NULL)");
                try {
                    cVarP8.H0();
                    cVarP8.close();
                } catch (Throwable th6) {
                    cVarP8.close();
                    throw th6;
                }
                break;
            case 9:
                p5.c cVarP9 = ((p5.a) obj).P0("SELECT * FROM RMLocalOcrQueue");
                try {
                    int iC = gb.c(cVarP9, DiagnosticsEntry.ID_KEY);
                    int iC2 = gb.c(cVarP9, "noteId");
                    int iC3 = gb.c(cVarP9, "pdfId");
                    int iC4 = gb.c(cVarP9, "pdfPageNumber");
                    int iC5 = gb.c(cVarP9, "enqueueTimestamp");
                    int iC6 = gb.c(cVarP9, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                    ArrayList arrayList = new ArrayList();
                    while (cVarP9.H0()) {
                        arrayList.add(new eo.d(cVarP9.isNull(iC) ? null : cVarP9.p0(iC), cVarP9.isNull(iC2) ? null : cVarP9.p0(iC2), cVarP9.isNull(iC3) ? null : cVarP9.p0(iC3), cVarP9.isNull(iC4) ? null : Integer.valueOf((int) cVarP9.getLong(iC4)), cVarP9.getLong(iC5), px.d.a((int) cVarP9.getLong(iC6))));
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarP9.close();
                }
            case 10:
                p5.c cVarP10 = ((p5.a) obj).P0("SELECT * FROM RMNoteWriteQueue WHERE operationType = 2");
                try {
                    int iC7 = gb.c(cVarP10, "noteId");
                    int iC8 = gb.c(cVarP10, "operationType");
                    int iC9 = gb.c(cVarP10, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                    int iC10 = gb.c(cVarP10, "noteName");
                    int iC11 = gb.c(cVarP10, "enqueueTimestamp");
                    ArrayList arrayList2 = new ArrayList();
                    while (cVarP10.H0()) {
                        arrayList2.add(new eo.f(cVarP10.isNull(iC7) ? null : cVarP10.p0(iC7), h8.a(Integer.valueOf((int) cVarP10.getLong(iC8))), px.d.a((int) cVarP10.getLong(iC9)), cVarP10.isNull(iC10) ? null : cVarP10.p0(iC10), cVarP10.getLong(iC11)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    cVarP10.close();
                }
            case 11:
                px.d dVar = px.d.QUEUE_ITEM_STATE_PENDING;
                p5.c cVarP11 = ((p5.a) obj).P0("SELECT * FROM RMNoteWriteQueue WHERE state = ?");
                try {
                    cVarP11.c(1, dVar.getNumber());
                    int iC12 = gb.c(cVarP11, "noteId");
                    int iC13 = gb.c(cVarP11, "operationType");
                    int iC14 = gb.c(cVarP11, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                    int iC15 = gb.c(cVarP11, "noteName");
                    int iC16 = gb.c(cVarP11, "enqueueTimestamp");
                    ArrayList arrayList3 = new ArrayList();
                    while (cVarP11.H0()) {
                        arrayList3.add(new eo.f(cVarP11.isNull(iC12) ? null : cVarP11.p0(iC12), h8.a(Integer.valueOf((int) cVarP11.getLong(iC13))), px.d.a((int) cVarP11.getLong(iC14)), cVarP11.isNull(iC15) ? null : cVarP11.p0(iC15), cVarP11.getLong(iC16)));
                        break;
                    }
                    return arrayList3;
                } finally {
                    cVarP11.close();
                }
            case 12:
                p5.c cVarP12 = ((p5.a) obj).P0("DELETE FROM RMNoteWriteQueue WHERE state = 3");
                try {
                    cVarP12.H0();
                    cVarP12.close();
                } catch (Throwable th7) {
                    cVarP12.close();
                    throw th7;
                }
                break;
            case 13:
                p5.c cVarP13 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMNoteWriteQueue WHERE state != 3");
                try {
                    return Integer.valueOf(cVarP13.H0() ? (int) cVarP13.getLong(0) : 0);
                } finally {
                    cVarP13.close();
                }
            case 14:
                px.b bVar = px.b.NOTE_WRITE_OPERATION_TYPE_CREATE;
                p5.c cVarP14 = ((p5.a) obj).P0("SELECT DISTINCT noteId FROM RMNoteWriteQueue WHERE state = 2 AND operationType = ?");
                try {
                    cVarP14.c(1, bVar.getNumber());
                    ArrayList arrayList4 = new ArrayList();
                    while (cVarP14.H0()) {
                        arrayList4.add(cVarP14.isNull(0) ? null : cVarP14.p0(0));
                        break;
                    }
                    return arrayList4;
                } finally {
                    cVarP14.close();
                }
            case 15:
                px.b bVar2 = px.b.NOTE_WRITE_OPERATION_TYPE_CREATE_ACCESS;
                p5.c cVarP15 = ((p5.a) obj).P0("SELECT * FROM RMNoteWriteQueue WHERE (state = 1 OR state = 2 OR state = 4) AND operationType = ? ");
                try {
                    cVarP15.c(1, bVar2.getNumber());
                    int iC17 = gb.c(cVarP15, "noteId");
                    int iC18 = gb.c(cVarP15, "operationType");
                    int iC19 = gb.c(cVarP15, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                    int iC20 = gb.c(cVarP15, "noteName");
                    int iC21 = gb.c(cVarP15, "enqueueTimestamp");
                    ArrayList arrayList5 = new ArrayList();
                    while (cVarP15.H0()) {
                        arrayList5.add(new eo.f(cVarP15.isNull(iC17) ? null : cVarP15.p0(iC17), h8.a(Integer.valueOf((int) cVarP15.getLong(iC18))), px.d.a((int) cVarP15.getLong(iC19)), cVarP15.isNull(iC20) ? null : cVarP15.p0(iC20), cVarP15.getLong(iC21)));
                        break;
                    }
                    return arrayList5;
                } finally {
                    cVarP15.close();
                }
            case 16:
                p5.c cVarP16 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMNoteWriteQueue");
                try {
                    return Integer.valueOf(cVarP16.H0() ? (int) cVarP16.getLong(0) : 0);
                } finally {
                    cVarP16.close();
                }
            case 17:
                p5.c cVarP17 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMNoteWriteQueue");
                try {
                    Integer numValueOf2 = null;
                    if (cVarP17.H0() && !cVarP17.isNull(0)) {
                        numValueOf2 = Integer.valueOf((int) cVarP17.getLong(0));
                        break;
                    }
                    return numValueOf2;
                } finally {
                    cVarP17.close();
                }
            case 18:
                p5.c cVarP18 = ((p5.a) obj).P0("UPDATE RMNoteWriteQueue SET state = 1 WHERE state = 4");
                try {
                    cVarP18.H0();
                    cVarP18.close();
                } catch (Throwable th8) {
                    cVarP18.close();
                    throw th8;
                }
                break;
            case 19:
                p5.c cVarP19 = ((p5.a) obj).P0("SELECT * FROM RMNoteWriteQueue");
                try {
                    int iC22 = gb.c(cVarP19, "noteId");
                    int iC23 = gb.c(cVarP19, "operationType");
                    int iC24 = gb.c(cVarP19, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
                    int iC25 = gb.c(cVarP19, "noteName");
                    int iC26 = gb.c(cVarP19, "enqueueTimestamp");
                    ArrayList arrayList6 = new ArrayList();
                    while (cVarP19.H0()) {
                        arrayList6.add(new eo.f(cVarP19.isNull(iC22) ? null : cVarP19.p0(iC22), h8.a(Integer.valueOf((int) cVarP19.getLong(iC23))), px.d.a((int) cVarP19.getLong(iC24)), cVarP19.isNull(iC25) ? null : cVarP19.p0(iC25), cVarP19.getLong(iC26)));
                        break;
                    }
                    return arrayList6;
                } finally {
                    cVarP19.close();
                }
            case 20:
                p5.c cVarP20 = ((p5.a) obj).P0("UPDATE RMNoteWriteQueue SET state = 1 WHERE state = 2 OR state = 4");
                try {
                    cVarP20.H0();
                    cVarP20.close();
                } catch (Throwable th9) {
                    cVarP20.close();
                    throw th9;
                }
                break;
            case 21:
                p5.c cVarP21 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMPagePreviewUploadQueue");
                try {
                    return Integer.valueOf(cVarP21.H0() ? (int) cVarP21.getLong(0) : 0);
                } finally {
                    cVarP21.close();
                }
            case 22:
                p5.c cVarP22 = ((p5.a) obj).P0("UPDATE RMPagePreviewUploadQueue SET state = 1 WHERE state = 2 OR state = 4");
                try {
                    cVarP22.H0();
                    cVarP22.close();
                } catch (Throwable th10) {
                    cVarP22.close();
                    throw th10;
                }
                break;
            case 23:
                p5.c cVarP23 = ((p5.a) obj).P0("SELECT DISTINCT noteId FROM RMPagePreviewUploadQueue WHERE state = 2");
                try {
                    ArrayList arrayList7 = new ArrayList();
                    while (cVarP23.H0()) {
                        arrayList7.add(cVarP23.isNull(0) ? null : cVarP23.p0(0));
                        break;
                    }
                    return arrayList7;
                } finally {
                    cVarP23.close();
                }
            case 24:
                p5.c cVarP24 = ((p5.a) obj).P0("DELETE FROM RMPagePreviewUploadQueue WHERE state = 3");
                try {
                    cVarP24.H0();
                    cVarP24.close();
                } catch (Throwable th11) {
                    cVarP24.close();
                    throw th11;
                }
                break;
            case 25:
                p5.c cVarP25 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMPagePreviewUploadQueue WHERE state != 3");
                try {
                    return Integer.valueOf(cVarP25.H0() ? (int) cVarP25.getLong(0) : 0);
                } finally {
                    cVarP25.close();
                }
            case 26:
                p5.c cVarP26 = ((p5.a) obj).P0("UPDATE RMPagePreviewUploadQueue SET state = 1 WHERE state = 4");
                try {
                    cVarP26.H0();
                    cVarP26.close();
                } catch (Throwable th12) {
                    cVarP26.close();
                    throw th12;
                }
                break;
            case 27:
                p5.c cVarP27 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMPagePreviewUploadQueue");
                try {
                    Integer numValueOf3 = null;
                    if (cVarP27.H0() && !cVarP27.isNull(0)) {
                        numValueOf3 = Integer.valueOf((int) cVarP27.getLong(0));
                        break;
                    }
                    return numValueOf3;
                } finally {
                    cVarP27.close();
                }
            case 28:
                p5.c cVarP28 = ((p5.a) obj).P0("SELECT * FROM RMPageSyncHistory WHERE maxTimestampOfSketchBlockFromLastSync > 0 OR maxTimestampOfSketchGroupFromLastSync > 0");
                try {
                    int iC27 = gb.c(cVarP28, "noteId");
                    int iC28 = gb.c(cVarP28, com.onesignal.inAppMessages.internal.g.PAGE_ID);
                    int iC29 = gb.c(cVarP28, "lastSyncTimestamp");
                    int iC30 = gb.c(cVarP28, "maxTimestampOfSketchBlockFromLastSync");
                    int iC31 = gb.c(cVarP28, ESQJm.YTfHJ);
                    ArrayList arrayList8 = new ArrayList();
                    while (cVarP28.H0()) {
                        arrayList8.add(new eo.i(cVarP28.isNull(iC27) ? null : cVarP28.p0(iC27), cVarP28.isNull(iC28) ? null : cVarP28.p0(iC28), cVarP28.getLong(iC29), cVarP28.getLong(iC30), cVarP28.getLong(iC31)));
                        break;
                    }
                    return arrayList8;
                } finally {
                    cVarP28.close();
                }
            default:
                p5.c cVarP29 = ((p5.a) obj).P0("SELECT pageId,lastSyncTimestamp FROM RMPageSyncHistory");
                try {
                    ArrayList arrayList9 = new ArrayList();
                    while (cVarP29.H0()) {
                        eo.h hVar = new eo.h();
                        if (cVarP29.isNull(0)) {
                            hVar.f18182a = null;
                        } else {
                            hVar.f18182a = cVarP29.p0(0);
                        }
                        hVar.f18183b = cVarP29.getLong(1);
                        arrayList9.add(hVar);
                        break;
                    }
                    return arrayList9;
                } finally {
                    cVarP29.close();
                }
        }
        return null;
    }
}
