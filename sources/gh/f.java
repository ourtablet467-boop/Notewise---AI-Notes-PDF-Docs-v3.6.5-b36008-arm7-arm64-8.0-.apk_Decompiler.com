package gh;

import com.google.mlkit.vision.digitalink.recognition.internal.DigitalInkRecognizerJni;
import h00.h1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fh.a f20605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f20606e;

    public f(fh.a aVar, d dVar) {
        super(8);
        this.f20605d = aVar;
        this.f20606e = dVar;
    }

    @Override // h00.h1
    public final /* bridge */ /* synthetic */ Object j(Object obj) {
        return new DigitalInkRecognizerJni((eh.b) obj, this.f20605d, this.f20606e);
    }
}
