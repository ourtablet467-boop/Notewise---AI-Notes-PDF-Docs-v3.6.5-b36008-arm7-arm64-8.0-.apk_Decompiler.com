package vd;

import ae.o;
import ae.r;
import android.util.Log;
import j.p;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p40.m;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ee.d f43110a;

    public d(ee.d userMetadata) {
        Intrinsics.checkNotNullParameter(userMetadata, "userMetadata");
        this.f43110a = userMetadata;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(jg.d rolloutsState) {
        int i11;
        Intrinsics.checkNotNullParameter(rolloutsState, "rolloutsState");
        ee.d dVar = this.f43110a;
        HashSet hashSet = rolloutsState.f25125a;
        Intrinsics.checkNotNullExpressionValue(hashSet, "getRolloutAssignments(...)");
        ArrayList arrayList = new ArrayList(m.e(hashSet, 10));
        Iterator it = hashSet.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i11 = 0;
            if (!zHasNext) {
                break;
            }
            jg.c cVar = (jg.c) ((jg.e) it.next());
            String str = cVar.f25120b;
            String str2 = cVar.f25122d;
            String strSubstring = cVar.f25123e;
            String str3 = cVar.f25121c;
            long j11 = cVar.f25124f;
            p pVar = o.f341a;
            if (strSubstring.length() > 256) {
                strSubstring = strSubstring.substring(0, 256);
            }
            arrayList.add(new ae.b(str, str2, strSubstring, str3, j11));
        }
        synchronized (((a8.a) dVar.f18075g)) {
            try {
                if (((a8.a) dVar.f18075g).u(arrayList)) {
                    ((zd.d) dVar.f18072d).f47872b.b(new r(i11, dVar, ((a8.a) dVar.f18075g).k()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Log.isLoggable("FirebaseCrashlytics", 3);
    }
}
