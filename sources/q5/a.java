package q5;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.Closeable;
import r5.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public interface a extends Closeable {
    int J0(ContentValues contentValues, Object[] objArr);

    boolean M();

    void P();

    void Q(String str);

    j S(String str);

    void W();

    void beginTransaction();

    boolean c0();

    Cursor e0(e eVar);

    void f0();

    void g0(String str, Object[] objArr);

    void h0();

    boolean isOpen();

    Cursor l0(String str);

    void n0();

    boolean z0();
}
