package y2;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f45872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f45873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LoudnessCodecController f45874c;

    public j() {
        i iVar = i.f45870b;
        this.f45872a = new HashSet();
        this.f45873b = iVar;
    }

    public final void a(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController = this.f45874c;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            tc.b.q(this.f45872a.add(mediaCodec));
        }
    }

    public final void b() {
        this.f45872a.clear();
        LoudnessCodecController loudnessCodecController = this.f45874c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    public final void c(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (this.f45872a.remove(mediaCodec) && (loudnessCodecController = this.f45874c) != null) {
            loudnessCodecController.removeMediaCodec(mediaCodec);
        }
    }

    public final void d(int i11) {
        LoudnessCodecController loudnessCodecController = this.f45874c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f45874c = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i11, com.google.common.util.concurrent.t.f9482b, new h(this));
        this.f45874c = loudnessCodecControllerCreate;
        Iterator it = this.f45872a.iterator();
        while (true) {
            while (it.hasNext()) {
                if (!loudnessCodecControllerCreate.addMediaCodec((MediaCodec) it.next())) {
                    it.remove();
                }
            }
            return;
        }
    }
}
