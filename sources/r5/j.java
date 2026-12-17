package r5;

import android.database.sqlite.SQLiteStatement;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends i implements q5.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SQLiteStatement f37714c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(SQLiteStatement delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f37714c = delegate;
    }

    public final int s() {
        return this.f37714c.executeUpdateDelete();
    }
}
