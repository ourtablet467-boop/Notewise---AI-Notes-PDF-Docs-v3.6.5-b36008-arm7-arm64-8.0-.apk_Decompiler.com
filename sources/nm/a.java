package nm;

import java.util.ArrayList;
import java.util.List;
import jm.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i00.b f30784a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(i00.b fetchDatabaseManagerWrapper, int i11) {
        switch (i11) {
            case 1:
                Intrinsics.checkNotNullParameter(fetchDatabaseManagerWrapper, "fetchDatabaseManagerWrapper");
                this.f30784a = fetchDatabaseManagerWrapper;
                break;
            default:
                Intrinsics.checkNotNullParameter(fetchDatabaseManagerWrapper, "fetchDatabaseManagerWrapper");
                this.f30784a = fetchDatabaseManagerWrapper;
                break;
        }
    }

    public ArrayList a(int i11, e download) {
        Intrinsics.checkNotNullParameter(download, "download");
        List listW = this.f30784a.w(i11);
        Intrinsics.checkNotNull(listW, "null cannot be cast to non-null type java.util.ArrayList<com.tonyodev.fetch2.Download>");
        ArrayList arrayList = (ArrayList) listW;
        int size = arrayList.size();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i13 >= size) {
                i12 = -1;
                break;
            }
            Object obj = arrayList.get(i13);
            i13++;
            if (((e) obj).f25140b == download.f25140b) {
                break;
            }
            i12++;
        }
        if (i12 != -1) {
            arrayList.set(i12, download);
        }
        return arrayList;
    }

    public void b(e downloadInfo) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        this.f30784a.v0(downloadInfo);
    }
}
