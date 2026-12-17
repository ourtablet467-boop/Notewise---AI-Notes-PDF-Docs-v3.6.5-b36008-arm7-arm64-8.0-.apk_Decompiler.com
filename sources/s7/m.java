package s7;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m implements com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f39034e = {"_data"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f39036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f39037d;

    public /* synthetic */ m(int i11, Object obj, Object obj2) {
        this.f39035b = i11;
        this.f39036c = obj;
        this.f39037d = obj2;
    }

    private final void c() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        switch (this.f39035b) {
            case 0:
                return File.class;
            default:
                return ((a0) this.f39037d).c();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        int i11 = this.f39035b;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        int i11 = this.f39035b;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.bumptech.glide.load.data.d
    public final int d() {
        switch (this.f39035b) {
            case 0:
                break;
        }
        return 1;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.bumptech.glide.load.data.d
    public final void e(com.bumptech.glide.l lVar, com.bumptech.glide.load.data.c cVar) {
        Object objWrap;
        switch (this.f39035b) {
            case 0:
                Cursor cursorQuery = ((Context) this.f39036c).getContentResolver().query((Uri) this.f39037d, f39034e, null, null, null);
                String string = null;
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            break;
                        }
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        cursorQuery.close();
                        throw th2;
                    }
                }
                if (!TextUtils.isEmpty(string)) {
                    cVar.f(new File(string));
                    return;
                }
                cVar.c(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.f39037d)));
                return;
            default:
                a0 a0Var = (a0) this.f39037d;
                byte[] bArr = (byte[]) this.f39036c;
                switch (a0Var.f39000b) {
                    case 1:
                        objWrap = ByteBuffer.wrap(bArr);
                        break;
                    default:
                        objWrap = new ByteArrayInputStream(bArr);
                        break;
                }
                cVar.f(objWrap);
                return;
        }
    }
}
