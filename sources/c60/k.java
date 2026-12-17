package c60;

import android.content.res.Resources;
import android.os.Process;
import androidx.datastore.core.CorruptionException;
import f60.p;
import g1.l1;
import g60.z;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import k50.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import na.ie;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k implements d50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4135b;

    public /* synthetic */ k(int i11) {
        this.f4135b = i11;
    }

    @Override // d50.a
    public final Object invoke(Object obj) throws Exception {
        switch (this.f4135b) {
            case 0:
                Intrinsics.checkNotNullParameter((a) obj, "<this>");
                return w.f31517a;
            case 1:
                Resources resources = (Resources) obj;
                Intrinsics.checkNotNullParameter(resources, "resources");
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 2:
                f6.c it = (f6.c) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return it;
            case 3:
                a buildSerialDescriptor = (a) obj;
                Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
                a.a(buildSerialDescriptor, "JsonPrimitive", new p(new am.f(3)));
                a.a(buildSerialDescriptor, "JsonNull", new p(new am.f(4)));
                a.a(buildSerialDescriptor, "JsonLiteral", new p(new am.f(5)));
                a.a(buildSerialDescriptor, "JsonObject", new p(new am.f(6)));
                a.a(buildSerialDescriptor, "JsonArray", new p(new am.f(7)));
                return w.f31517a;
            case 4:
                Map.Entry entry = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(entry, "<destruct>");
                String str = (String) entry.getKey();
                f60.m mVar = (f60.m) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                z.a(sb2, str);
                sb2.append(':');
                sb2.append(mVar);
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            case 5:
                File file = (File) obj;
                Intrinsics.checkNotNullParameter(file, "it");
                Intrinsics.checkNotNullParameter(file, "file");
                String filePath = file.getCanonicalFile().getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(filePath, "getAbsolutePath(...)");
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                return new l1(filePath);
            case 6:
                p5.c it2 = (p5.c) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                return Boolean.valueOf(it2.H0());
            case 7:
                p5.c statement = (p5.c) obj;
                Intrinsics.checkNotNullParameter(statement, "statement");
                q40.i iVar = new q40.i();
                while (statement.H0()) {
                    iVar.add(Integer.valueOf((int) statement.getLong(0)));
                }
                return ie.a(iVar);
            case 8:
                Map.Entry entry2 = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(entry2, "<destruct>");
                String str2 = (String) entry2.getKey();
                Object value = entry2.getValue();
                StringBuilder sbD = z.d.d(str2, " : ");
                if (value instanceof Object[]) {
                    value = Arrays.toString((Object[]) value);
                    Intrinsics.checkNotNullExpressionValue(value, "toString(...)");
                }
                sbD.append(value);
                return sbD.toString();
            case 9:
                return ((ov.c) obj).w();
            case 10:
                return Boolean.valueOf(obj == null);
            case 11:
                CorruptionException ex2 = (CorruptionException) obj;
                Intrinsics.checkNotNullParameter(ex2, "ex");
                Reflection.getOrCreateKotlinClass(je.c.class).getSimpleName();
                Process.myPid();
                return new k1.a(true);
            case 12:
                Map.Entry entry3 = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(entry3, "entry");
                Object value2 = entry3.getValue();
                return df.f.m(new StringBuilder("  "), ((k1.d) entry3.getKey()).f25438a, " = ", value2 instanceof byte[] ? p40.i.s((byte[]) value2, ", ", null, 56) : String.valueOf(entry3.getValue()));
            case 13:
                String it3 = (String) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                if (r.s(it3)) {
                    return it3.length() < 4 ? "    " : it3;
                }
                return "    ".concat(it3);
            case 14:
                CorruptionException ex3 = (CorruptionException) obj;
                Intrinsics.checkNotNullParameter(ex3, "ex");
                return ng.i.f30745c;
            case 15:
                p5.c cVarP0 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMFileSyncQueue");
                try {
                    Integer numValueOf = null;
                    if (cVarP0.H0() && !cVarP0.isNull(0)) {
                        numValueOf = Integer.valueOf((int) cVarP0.getLong(0));
                        break;
                    }
                    return numValueOf;
                } finally {
                    cVarP0.close();
                }
            case 16:
                p5.c cVarP1 = ((p5.a) obj).P0("UPDATE RMFileSyncQueue SET state = 1 WHERE state = 2 OR state = 4");
                try {
                    cVarP1.H0();
                    return null;
                } finally {
                    cVarP1.close();
                }
            case 17:
                p5.c cVarP2 = ((p5.a) obj).P0("SELECT DISTINCT noteId FROM RMFileSyncQueue WHERE state = 2 AND noteId IS NOT NULL");
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cVarP2.H0()) {
                        arrayList.add(cVarP2.isNull(0) ? null : cVarP2.p0(0));
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarP2.close();
                }
            case 18:
                p5.c cVarP3 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMFileSyncQueue WHERE state != 3");
                try {
                    return Integer.valueOf(cVarP3.H0() ? (int) cVarP3.getLong(0) : 0);
                } finally {
                    cVarP3.close();
                }
            case 19:
                p5.c cVarP4 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMFileSyncQueue");
                try {
                    return Integer.valueOf(cVarP4.H0() ? (int) cVarP4.getLong(0) : 0);
                } finally {
                    cVarP4.close();
                }
            case 20:
                p5.c cVarP5 = ((p5.a) obj).P0("DELETE FROM RMFileSyncQueue WHERE state = 3");
                try {
                    cVarP5.H0();
                    return null;
                } finally {
                    cVarP5.close();
                }
            case 21:
                p5.c cVarP6 = ((p5.a) obj).P0("UPDATE RMFileSyncQueue SET state = 1 WHERE state = 4");
                try {
                    cVarP6.H0();
                    return null;
                } finally {
                    cVarP6.close();
                }
            case 22:
                p5.c cVarP7 = ((p5.a) obj).P0("DELETE FROM RMFirestoreOperationQueue WHERE state = 3");
                try {
                    cVarP7.H0();
                    return null;
                } finally {
                    cVarP7.close();
                }
            case 23:
                p5.c cVarP8 = ((p5.a) obj).P0("SELECT id FROM RMFirestoreOperationQueue WHERE state = 1 ORDER BY enqueueTimestamp ASC LIMIT 1");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    while (cVarP8.H0()) {
                        arrayList2.add(cVarP8.isNull(0) ? null : cVarP8.p0(0));
                        break;
                    }
                    return arrayList2;
                } finally {
                    cVarP8.close();
                }
            case 24:
                p5.c cVarP9 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMFirestoreOperationQueue");
                try {
                    return Integer.valueOf(cVarP9.H0() ? (int) cVarP9.getLong(0) : 0);
                } finally {
                    cVarP9.close();
                }
            case 25:
                p5.c cVarP10 = ((p5.a) obj).P0("SELECT DISTINCT noteId FROM RMFirestoreOperationQueue WHERE state = 2 AND noteId IS NOT NULL");
                try {
                    ArrayList arrayList3 = new ArrayList();
                    while (cVarP10.H0()) {
                        arrayList3.add(cVarP10.isNull(0) ? null : cVarP10.p0(0));
                        break;
                    }
                    return arrayList3;
                } finally {
                    cVarP10.close();
                }
            case 26:
                p5.c cVarP11 = ((p5.a) obj).P0("UPDATE RMFirestoreOperationQueue SET state = 1 WHERE state = 4");
                try {
                    cVarP11.H0();
                    return null;
                } finally {
                    cVarP11.close();
                }
            case 27:
                p5.c cVarP12 = ((p5.a) obj).P0("SELECT COUNT(*) FROM RMFirestoreOperationQueue");
                try {
                    Integer numValueOf2 = null;
                    if (cVarP12.H0() && !cVarP12.isNull(0)) {
                        numValueOf2 = Integer.valueOf((int) cVarP12.getLong(0));
                        break;
                    }
                    return numValueOf2;
                } finally {
                    cVarP12.close();
                }
            case 28:
                p5.c cVarP13 = ((p5.a) obj).P0("UPDATE RMFirestoreOperationQueue SET state = 1 WHERE state = 2 OR state = 4");
                try {
                    cVarP13.H0();
                    return null;
                } finally {
                    cVarP13.close();
                }
            default:
                p5.c cVarP14 = ((p5.a) obj).P0("SELECT id, noteId, pageId, state, enqueueTimestamp FROM RMFirestoreOperationQueue");
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (cVarP14.H0()) {
                        eo.b bVar = new eo.b();
                        if (!cVarP14.isNull(0)) {
                            cVarP14.p0(0);
                        }
                        if (cVarP14.isNull(1)) {
                            bVar.f18157a = null;
                        } else {
                            bVar.f18157a = cVarP14.p0(1);
                        }
                        if (!cVarP14.isNull(2)) {
                            cVarP14.p0(2);
                        }
                        bVar.f18158b = px.d.a((int) cVarP14.getLong(3));
                        cVarP14.getLong(4);
                        arrayList4.add(bVar);
                        break;
                    }
                    return arrayList4;
                } finally {
                    cVarP14.close();
                }
        }
    }

    public /* synthetic */ k(je.c cVar) {
        this.f4135b = 11;
    }
}
