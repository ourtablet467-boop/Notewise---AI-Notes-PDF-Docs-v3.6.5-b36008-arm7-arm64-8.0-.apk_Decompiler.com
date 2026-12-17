package l2;

import android.media.AudioFocusRequest;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f26944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f26945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k2.g f26946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AudioFocusRequest f26947e;

    public e(int i11, b bVar, Handler handler, k2.g gVar, boolean z5) {
        this.f26943a = i11;
        this.f26945c = handler;
        this.f26946d = gVar;
        this.f26944b = bVar;
        this.f26947e = new AudioFocusRequest.Builder(i11).setAudioAttributes(gVar.a()).setWillPauseWhenDucked(false).setOnAudioFocusChangeListener(bVar, handler).setAcceptsDelayedFocusGain(z5).build();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (this.f26943a != eVar.f26943a || !equals(eVar.f26944b) || !Objects.equals(this.f26945c, eVar.f26945c) || !Objects.equals(this.f26946d, eVar.f26946d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f26943a), this.f26944b, this.f26945c, this.f26946d, Boolean.FALSE);
    }
}
