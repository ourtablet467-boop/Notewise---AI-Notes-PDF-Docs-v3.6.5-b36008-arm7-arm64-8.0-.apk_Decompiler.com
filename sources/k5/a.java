package k5;

import kotlin.jvm.internal.Intrinsics;
import o40.g;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25817b;

    public a(int i11, int i12) {
        this.f25816a = i11;
        this.f25817b = i12;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a(p5.a connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (connection instanceof s5.a) {
            b(((s5.a) connection).f38921b);
        } else {
            Intrinsics.checkNotNullParameter("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.", "message");
            throw new g("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b(q5.a db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.", "message");
        throw new g("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }
}
