package eo;

import ao.n;
import ao.t;
import cy.na;
import java.util.Locale;
import oa.bc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final px.a f18153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final na f18154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public px.d f18155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18156f;

    public a(String str, String str2, px.a aVar, na naVar, px.d dVar, long j11) {
        this.f18151a = str;
        this.f18152b = str2;
        this.f18153c = aVar;
        this.f18154d = naVar;
        this.f18155e = dVar;
        this.f18156f = j11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        String str;
        na naVar = na.STATIC_FILE_TYPE_UNKNOWN;
        na naVar2 = this.f18154d;
        if (!naVar2.equals(naVar)) {
            px.a aVar = px.a.FILE_SYNC_TYPE_UNKNOWN;
            px.a aVar2 = this.f18153c;
            if (!aVar2.equals(aVar)) {
                Locale.getDefault();
                int iOrdinal = naVar2.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        str = ao.e.COLLECTION_NAME;
                    } else if (iOrdinal == 2) {
                        str = n.COLLECTION_NAME;
                    } else if (iOrdinal == 3) {
                        str = "audio";
                    } else if (iOrdinal == 4) {
                        str = t.COLLECTION_NAME;
                    } else if (iOrdinal != 5) {
                        throw new IncompatibleClassChangeError();
                    }
                    String strF = bc.f(aVar2);
                    return df.f.m(k2.a.Y("RMFileSyncQueue [", str, ", ", strF, ", "), bc.i(this.f18155e), "] ", this.f18151a);
                }
                str = "unknown";
                String strF2 = bc.f(aVar2);
                return df.f.m(k2.a.Y("RMFileSyncQueue [", str, ", ", strF2, ", "), bc.i(this.f18155e), "] ", this.f18151a);
            }
        }
        return "item with unknown type";
    }
}
