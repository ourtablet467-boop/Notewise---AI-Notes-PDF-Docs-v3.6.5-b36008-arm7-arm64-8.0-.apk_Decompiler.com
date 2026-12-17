package v7;

import android.graphics.Bitmap;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements o7.y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f42317b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f42318c;

    public c0(byte[] bArr) {
        i8.f.c(bArr, "Argument must not be null");
        this.f42318c = bArr;
    }

    private final void a() {
    }

    private final void d() {
    }

    private final void f() {
    }

    @Override // o7.y
    public final void b() {
        int i11 = this.f42317b;
    }

    @Override // o7.y
    public final int c() {
        switch (this.f42317b) {
            case 0:
                return i8.l.c((Bitmap) this.f42318c);
            case 1:
                return ((byte[]) this.f42318c).length;
            default:
                return 1;
        }
    }

    @Override // o7.y
    public final Class e() {
        switch (this.f42317b) {
            case 0:
                return Bitmap.class;
            case 1:
                return byte[].class;
            default:
                return ((File) this.f42318c).getClass();
        }
    }

    @Override // o7.y
    public final Object get() {
        switch (this.f42317b) {
            case 0:
                return (Bitmap) this.f42318c;
            case 1:
                return (byte[]) this.f42318c;
            default:
                return (File) this.f42318c;
        }
    }

    public c0(File file) {
        i8.f.c(file, "Argument must not be null");
        this.f42318c = file;
    }

    public c0(Bitmap bitmap) {
        this.f42318c = bitmap;
    }
}
