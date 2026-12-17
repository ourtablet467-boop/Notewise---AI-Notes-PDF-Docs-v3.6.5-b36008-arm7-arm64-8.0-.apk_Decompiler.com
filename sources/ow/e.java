package ow;

import android.widget.SeekBar;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f33602a;

    public e(f fVar) {
        this.f33602a = fVar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i11, boolean z5) {
        if (z5) {
            f fVar = this.f33602a;
            long jG = fVar.g();
            long jMax = 0;
            if (jG <= 0) {
                return;
            }
            if (jG > 0) {
                jMax = (((long) Math.max(0, Math.min(i11, 1000))) * jG) / 1000;
            }
            fVar.F = jMax;
            f.a(fVar, jMax);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        f fVar = this.f33602a;
        fVar.f33621p0 = true;
        fVar.removeCallbacks(fVar.f33609h);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        f fVar = this.f33602a;
        fVar.f33621p0 = false;
        int progress = seekBar.getProgress();
        long jG = fVar.g();
        long jMax = 0;
        if (jG > 0) {
            jMax = (((long) Math.max(0, Math.min(progress, 1000))) * jG) / 1000;
        }
        fVar.F = jMax;
        f.a(fVar, jMax);
        fVar.x();
        Runnable runnable = fVar.A0;
        if (runnable != null) {
            runnable.run();
        }
        fVar.m();
        fVar.q();
    }
}
