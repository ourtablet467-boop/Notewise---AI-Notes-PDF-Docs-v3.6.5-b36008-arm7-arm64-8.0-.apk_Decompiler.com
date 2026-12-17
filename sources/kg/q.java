package kg;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import la.l8;
import na.ge;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class q {
    public static g1.g0 b(g1.d1 serializer, c7.d dVar, s50.c scope, Function0 produceFile) {
        p40.s migrations = p40.s.f34277b;
        try {
            System.loadLibrary("datastore_shared_counter");
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(produceFile, "produceFile");
            g1.i0 i0Var = new g1.i0(serializer, new c60.g(scope, 5), produceFile);
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            return new g1.g0(i0Var, ge.c(new c5.c(migrations, (t40.c) null, 1)), dVar, scope);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return l8.a(serializer, dVar, migrations, scope, produceFile);
        }
    }

    public static void c(File file) throws IOException {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return;
        }
        if (parentFile.exists() && !parentFile.isDirectory() && Intrinsics.areEqual(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
            throw new IOException("Failed to delete conflicting file: " + parentFile);
        }
        if (parentFile.isDirectory()) {
            return;
        }
        try {
            Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
        } catch (Exception e10) {
            throw new IOException("Failed to create directory: " + parentFile, e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r9 == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [kf.e] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kf.e r8, v40.c r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof kg.y
            if (r0 == 0) goto L13
            r0 = r9
            kg.y r0 = (kg.y) r0
            int r1 = r0.f26469e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26469e = r1
            goto L18
        L13:
            kg.y r0 = new kg.y
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f26467c
            u40.a r1 = u40.a.f40975b
            int r2 = r0.f26469e
            r3 = 2
            r4 = 1
            r5 = 0
            java.lang.String r5 = com.onesignal.common.threading.sag.isCTHrQmz.QJQbu
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r8 = r0.f26466b
            java.lang.String r8 = (java.lang.String) r8
            na.sc.b(r9)     // Catch: java.lang.Exception -> L88
            goto L82
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            java.lang.Object r8 = r0.f26466b
            kf.e r8 = (kf.e) r8
            na.sc.b(r9)     // Catch: java.lang.Exception -> L6a
            goto L5e
        L41:
            na.sc.b(r9)
            r9 = r8
            kf.d r9 = (kf.d) r9     // Catch: java.lang.Exception -> L6a
            com.google.android.gms.tasks.Task r8 = r9.d()     // Catch: java.lang.Exception -> L6a
            java.lang.String r2 = "getToken(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r2)     // Catch: java.lang.Exception -> L69
            r0.f26466b = r9     // Catch: java.lang.Exception -> L69
            r0.f26469e = r4     // Catch: java.lang.Exception -> L69
            java.lang.Object r8 = oa.id.a(r8, r0)     // Catch: java.lang.Exception -> L69
            if (r8 != r1) goto L5b
            goto L81
        L5b:
            r6 = r9
            r9 = r8
            r8 = r6
        L5e:
            kf.a r9 = (kf.a) r9     // Catch: java.lang.Exception -> L6a
            java.lang.String r9 = r9.f26244a     // Catch: java.lang.Exception -> L6a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)     // Catch: java.lang.Exception -> L6a
            r6 = r9
            r9 = r8
            r8 = r6
            goto L6c
        L69:
            r8 = r9
        L6a:
            r9 = r8
            r8 = r5
        L6c:
            kf.d r9 = (kf.d) r9     // Catch: java.lang.Exception -> L88
            com.google.android.gms.tasks.Task r9 = r9.c()     // Catch: java.lang.Exception -> L88
            java.lang.String r2 = "getId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r2)     // Catch: java.lang.Exception -> L88
            r0.f26466b = r8     // Catch: java.lang.Exception -> L88
            r0.f26469e = r3     // Catch: java.lang.Exception -> L88
            java.lang.Object r9 = oa.id.a(r9, r0)     // Catch: java.lang.Exception -> L88
            if (r9 != r1) goto L82
        L81:
            return r1
        L82:
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> L88
            if (r9 != 0) goto L87
            goto L88
        L87:
            r5 = r9
        L88:
            kg.z r9 = new kg.z
            r9.<init>(r5, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kg.q.a(kf.e, v40.c):java.lang.Object");
    }
}
