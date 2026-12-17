package u7;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import m7.h;
import m7.i;
import m7.j;
import v7.l;
import v7.o;
import v7.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f41005a = w.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f41006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f41007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m7.a f41008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f41009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f41010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f41011g;

    public b(int i11, int i12, i iVar) {
        this.f41006b = i11;
        this.f41007c = i12;
        this.f41008d = (m7.a) iVar.c(o.f42364f);
        this.f41009e = (l) iVar.c(l.f42344g);
        h hVar = o.f42367i;
        this.f41010f = iVar.c(hVar) != null && ((Boolean) iVar.c(hVar)).booleanValue();
        this.f41011g = (j) iVar.c(o.f42365g);
    }

    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.f41005a.c(this.f41006b, this.f41007c, this.f41010f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f41008d == m7.a.f28556c) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int width = this.f41006b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f41007c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fB = this.f41009e.b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fB);
        int iRound2 = Math.round(fB * size.getHeight());
        if (Log.isLoggable("ImageDecoder", 2)) {
            size.getWidth();
            size.getHeight();
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        j jVar = this.f41011g;
        if (jVar != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((jVar == j.f28568b && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
                return;
            }
            imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
        }
    }
}
