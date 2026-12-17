package kb;

import android.database.sqlite.SQLiteDatabase;
import java.io.File;
import k50.r;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26237c;

    public /* synthetic */ d() {
        this.f26236b = 2;
    }

    public static void d(String str) {
        if (!r.l(str, ":memory:", true)) {
            int length = str.length() - 1;
            int i11 = 0;
            boolean z5 = false;
            while (i11 <= length) {
                boolean z11 = Intrinsics.compare((int) str.charAt(!z5 ? i11 : length), 32) <= 0;
                if (z5) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i11++;
                } else {
                    z5 = true;
                }
            }
            if (str.subSequence(i11, length + 1).toString().length() == 0) {
            } else {
                try {
                    SQLiteDatabase.deleteDatabase(new File(str));
                } catch (Exception unused) {
                }
            }
        }
    }

    public static String e(int i11) {
        return "" + ((char) ((i11 >> 24) & 255)) + ((char) ((i11 >> 16) & 255)) + ((char) ((i11 >> 8) & 255)) + ((char) (i11 & 255));
    }

    public void b(int i11) {
        this.f26237c = i11 | this.f26237c;
    }

    public boolean f(int i11) {
        return (this.f26237c & i11) == i11;
    }

    public abstract int g();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public void n(r5.c db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
    }

    public abstract void o(r5.c cVar);

    public abstract void p(r5.c cVar, int i11, int i12);

    public abstract void q(r5.c cVar);

    public abstract void r(r5.c cVar, int i11, int i12);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String toString() {
        switch (this.f26236b) {
            case 1:
                return e(this.f26237c);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ d(int i11, int i12) {
        this.f26236b = i12;
        this.f26237c = i11;
    }
}
