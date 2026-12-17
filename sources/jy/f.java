package jy;

import android.view.ViewTreeObserver;
import com.yygg.note.app.shared.ui.WaveformAnimationView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WaveformAnimationView f25361c;

    public /* synthetic */ f(WaveformAnimationView waveformAnimationView, int i11) {
        this.f25360b = i11;
        this.f25361c = waveformAnimationView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i11 = this.f25360b;
        WaveformAnimationView waveformAnimationView = this.f25361c;
        switch (i11) {
            case 0:
                if (waveformAnimationView.getHeight() > 0) {
                    waveformAnimationView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int i12 = WaveformAnimationView.f15539n;
                    waveformAnimationView.b();
                }
                break;
            default:
                if (waveformAnimationView.getHeight() > 0) {
                    waveformAnimationView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    waveformAnimationView.f15550m = false;
                    waveformAnimationView.b();
                }
                break;
        }
    }
}
