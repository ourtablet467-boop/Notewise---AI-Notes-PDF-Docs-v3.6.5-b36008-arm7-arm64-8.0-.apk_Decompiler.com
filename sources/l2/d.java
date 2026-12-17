package l2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import r2.f0;
import tc.b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f26935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f26936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f0 f26937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k2.g f26938d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26940f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f26942h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f26941g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26939e = 0;

    public d(Context context, Looper looper, f0 f0Var) {
        this.f26935a = tc.b.v(new c(context, 0));
        this.f26937c = f0Var;
        this.f26936b = new Handler(looper);
    }

    public final void a() {
        int i11 = this.f26939e;
        if (i11 != 1) {
            if (i11 == 0) {
                return;
            }
            if (this.f26942h != null) {
                AudioManager audioManager = (AudioManager) this.f26935a.get();
                AudioFocusRequest audioFocusRequest = this.f26942h.f26947e;
                audioFocusRequest.getClass();
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            }
        }
    }

    public final void b(int i11) {
        f0 f0Var = this.f26937c;
        if (f0Var != null) {
            f0Var.f37326i.b(33, i11, 0).b();
        }
    }

    public final void c(int i11) {
        if (this.f26939e == i11) {
            return;
        }
        this.f26939e = i11;
        float f10 = i11 == 4 ? 0.2f : 1.0f;
        if (this.f26941g == f10) {
            return;
        }
        this.f26941g = f10;
        f0 f0Var = this.f26937c;
        if (f0Var != null) {
            f0Var.f37326i.g(34);
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [l2.b] */
    public final int d(int i11, boolean z5) {
        int i12;
        c3.c cVar;
        if (i11 == 1 || (i12 = this.f26940f) != 1) {
            a();
            c(0);
            return 1;
        }
        if (!z5) {
            int i13 = this.f26939e;
            if (i13 == 1) {
                return -1;
            }
            if (i13 == 3) {
                return 0;
            }
        } else if (this.f26939e != 2) {
            e eVar = this.f26942h;
            if (eVar == null) {
                if (eVar == null) {
                    cVar = new c3.c(2);
                    cVar.f3907d = k2.g.f25520b;
                    cVar.f3905b = i12;
                } else {
                    c3.c cVar2 = new c3.c(2);
                    cVar2.f3905b = eVar.f26943a;
                    cVar2.f3907d = eVar.f26946d;
                    cVar = cVar2;
                }
                k2.g gVar = this.f26938d;
                gVar.getClass();
                cVar.f3907d = gVar;
                cVar.f3906c = true;
                ?? r11 = new AudioManager.OnAudioFocusChangeListener() { // from class: l2.b
                    @Override // android.media.AudioManager.OnAudioFocusChangeListener
                    public final void onAudioFocusChange(int i14) {
                        d dVar = this.f26932a;
                        dVar.getClass();
                        if (i14 == -3 || i14 == -2) {
                            if (i14 != -2) {
                                dVar.c(4);
                                return;
                            } else {
                                dVar.b(0);
                                dVar.c(3);
                                return;
                            }
                        }
                        if (i14 == -1) {
                            dVar.b(-1);
                            dVar.a();
                            dVar.c(1);
                        } else if (i14 != 1) {
                            k2.a.c0(i14, "Unknown focus change type: ");
                        } else {
                            dVar.c(2);
                            dVar.b(1);
                        }
                    }
                };
                Handler handler = this.f26936b;
                handler.getClass();
                this.f26942h = new e(cVar.f3905b, r11, handler, (k2.g) cVar.f3907d, cVar.f3906c);
            }
            AudioManager audioManager = (AudioManager) this.f26935a.get();
            AudioFocusRequest audioFocusRequest = this.f26942h.f26947e;
            audioFocusRequest.getClass();
            int iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequest);
            if (iRequestAudioFocus == 1 || iRequestAudioFocus == 2) {
                c(2);
                return 1;
            }
            c(1);
            return -1;
        }
        return 1;
    }
}
