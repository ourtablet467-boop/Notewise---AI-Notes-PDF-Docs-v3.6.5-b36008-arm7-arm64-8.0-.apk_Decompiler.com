package ow;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import bc.h;
import com.yygg.note.app.R;
import cy.na;
import h00.h1;
import j3.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k2.a0;
import k2.c0;
import k2.f0;
import k2.w;
import k2.x;
import k2.z;
import n2.l;
import oa.hd;
import r2.g1;
import r2.j;
import r2.y;
import uc.d1;
import uc.f1;
import uc.w3;
import uc.z3;
import vo.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends FrameLayout {
    public static final /* synthetic */ int E0 = 0;
    public final s5.e A;
    public Runnable A0;
    public final d B;
    public Runnable B0;
    public y C;
    public Runnable C0;
    public View D;
    public boolean D0;
    public String E;
    public long F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f33603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PlayerView f33604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageButton f33605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatSeekBar f33606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f33607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f33608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f33609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f33610i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f33611j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f33612l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f33613l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f33614m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f33615m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f33616n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f33617n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f33618o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f33619o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f33620p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f33621p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f33622q;
    public boolean q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f33623r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public long f33624r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f33625s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public long f33626s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f33627t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f33628t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f33629u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f33630u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f33631v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f33632v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f33633w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f33634w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FrameLayout.LayoutParams f33635x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public float f33636x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final FrameLayout.LayoutParams f33637y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public float f33638y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final GradientDrawable f33639z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f33640z0;

    /* JADX WARN: Type inference failed for: r0v1, types: [ow.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [ow.b] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public f(Context context, i iVar, s5.e eVar) {
        super(context);
        this.f33607f = new Rect();
        final int i11 = 0;
        this.f33608g = new Runnable(this) { // from class: ow.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ f f33598c;

            {
                this.f33598c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i11) {
                    case 0:
                        f fVar = this.f33598c;
                        fVar.x();
                        if (fVar.q0 && fVar.C != null && !fVar.J) {
                            fVar.postDelayed(fVar.f33608g, 100L);
                        }
                        break;
                    default:
                        f fVar2 = this.f33598c;
                        if (!fVar2.f33613l0 && fVar2.f33615m0) {
                            if (!fVar2.f33621p0) {
                                fVar2.f33615m0 = false;
                                fVar2.v();
                            }
                        }
                        break;
                }
            }
        };
        final int i12 = 1;
        this.f33609h = new Runnable(this) { // from class: ow.b

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ f f33598c;

            {
                this.f33598c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i12) {
                    case 0:
                        f fVar = this.f33598c;
                        fVar.x();
                        if (fVar.q0 && fVar.C != null && !fVar.J) {
                            fVar.postDelayed(fVar.f33608g, 100L);
                        }
                        break;
                    default:
                        f fVar2 = this.f33598c;
                        if (!fVar2.f33613l0 && fVar2.f33615m0) {
                            if (!fVar2.f33621p0) {
                                fVar2.f33615m0 = false;
                                fVar2.v();
                            }
                        }
                        break;
                }
            }
        };
        this.B = new d(this);
        this.F = 0L;
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.f33613l0 = false;
        this.f33615m0 = false;
        this.f33617n0 = true;
        this.f33619o0 = true;
        this.f33621p0 = false;
        this.q0 = false;
        this.f33624r0 = 0L;
        this.f33626s0 = 0L;
        this.f33628t0 = true;
        this.f33630u0 = false;
        this.f33632v0 = false;
        this.f33634w0 = false;
        this.f33636x0 = 1.0f;
        this.f33638y0 = 1.0f;
        this.D0 = false;
        this.f33603b = iVar;
        this.A = eVar;
        setClipChildren(false);
        setClipToPadding(false);
        setBackgroundColor(0);
        setClickable(false);
        setFocusable(false);
        this.f33631v = -1;
        this.f33633w = m0.a.h(-1, 110);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.video_widget_seekbar_track_height);
        this.f33612l = dimensionPixelSize;
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.video_widget_seekbar_touch_height);
        this.f33614m = dimensionPixelSize2;
        this.f33620p = context.getResources().getDimensionPixelSize(R.dimen.video_widget_seekbar_max_width);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.video_widget_seekbar_thumb_size);
        this.f33622q = dimensionPixelSize3;
        this.f33627t = context.getResources().getDimensionPixelSize(R.dimen.video_widget_control_min_edge_margin);
        this.f33629u = context.getResources().getDimensionPixelSize(R.dimen.video_widget_minimum_center_button_seekbar_gap);
        LayoutInflater.from(context).inflate(R.layout.view_video_widget_player, this);
        int i13 = R.id.play_pause_button;
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) hd.a(this, R.id.play_pause_button);
        if (appCompatImageButton != null) {
            i13 = R.id.player_view;
            PlayerView playerView = (PlayerView) hd.a(this, R.id.player_view);
            if (playerView != null) {
                i13 = R.id.seek_bar;
                AppCompatSeekBar appCompatSeekBar = (AppCompatSeekBar) hd.a(this, R.id.seek_bar);
                if (appCompatSeekBar != null) {
                    this.f33604c = playerView;
                    playerView.setOnTouchListener(new h(1));
                    this.f33605d = appCompatImageButton;
                    appCompatImageButton.setOnClickListener(new ax.c(this, 29));
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) appCompatImageButton.getLayoutParams();
                    this.f33635x = layoutParams;
                    this.f33610i = layoutParams.width;
                    this.f33611j = appCompatImageButton.getPaddingLeft();
                    this.f33606e = appCompatSeekBar;
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    gradientDrawable.setColor(-1);
                    this.f33639z = gradientDrawable;
                    appCompatSeekBar.setOnSeekBarChangeListener(new e(this));
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) appCompatSeekBar.getLayoutParams();
                    this.f33637y = layoutParams2;
                    int i14 = layoutParams2.height;
                    this.k = i14;
                    this.f33616n = appCompatSeekBar.getMinimumWidth();
                    this.f33618o = layoutParams2.width;
                    this.f33623r = Math.max(layoutParams2.leftMargin, layoutParams2.rightMargin);
                    this.f33625s = layoutParams2.bottomMargin;
                    this.f33640z0 = dimensionPixelSize2;
                    gradientDrawable.setSize(dimensionPixelSize3, dimensionPixelSize3);
                    appCompatSeekBar.setThumb(gradientDrawable);
                    y(i14, dimensionPixelSize);
                    u();
                    v();
                    return;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(getResources().getResourceName(i13)));
    }

    public static void a(f fVar, long j11) {
        y yVar = fVar.C;
        if (yVar == null) {
            return;
        }
        fVar.I = false;
        yVar.z(5, j11);
        if (fVar.C != null && !fVar.J && !fVar.G && !fVar.j()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - fVar.f33626s0 >= 66) {
                fVar.f33626s0 = jElapsedRealtime;
                fVar.C.x();
                fVar.C.w();
            }
        }
        fVar.f33604c.invalidate();
    }

    public static void b(View view, boolean z5, boolean z11) {
        int i11 = 0;
        boolean z12 = view.getVisibility() == 0;
        float f10 = 1.0f;
        if (!z11) {
            view.animate().cancel();
            if (!z5) {
                f10 = 0.0f;
            }
            view.setAlpha(f10);
            if (!z5) {
                i11 = 8;
            }
            view.setVisibility(i11);
            return;
        }
        if (!z5) {
            if (!z12 || view.getAlpha() <= 0.01f) {
                view.setAlpha(0.0f);
                view.setVisibility(8);
                return;
            } else {
                view.animate().cancel();
                view.animate().alpha(0.0f).setDuration(150L).withEndAction(new c(view, 0)).start();
                return;
            }
        }
        if (!z12 || view.getAlpha() < 0.99f) {
            view.animate().cancel();
            if (!z12) {
                view.setAlpha(0.0f);
                view.setVisibility(0);
            }
            view.animate().alpha(1.0f).setDuration(150L).start();
        }
    }

    public final void c() {
        y yVar = this.C;
        if (yVar == null) {
            return;
        }
        if (this.q0 && !this.J && this.G) {
            yVar.x();
        } else {
            if (j()) {
                this.C.w();
            }
        }
    }

    public final void d() {
        this.q0 = false;
        removeCallbacks(this.f33608g);
        if (this.C != null) {
            this.F = f();
            n();
        }
        this.E = null;
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.f33613l0 = false;
        this.f33615m0 = false;
        this.f33617n0 = true;
        this.f33619o0 = true;
        this.F = 0L;
        this.D = null;
        this.f33624r0 = 0L;
        this.f33621p0 = false;
        removeCallbacks(this.f33609h);
        this.f33606e.setProgress(0);
        this.f33630u0 = false;
        this.f33632v0 = false;
        this.f33634w0 = false;
        this.f33636x0 = 1.0f;
        this.f33638y0 = 1.0f;
        this.f33640z0 = this.f33614m;
        w(false);
        n();
        v();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        return h(motionEvent.getX(), motionEvent.getY(), motionEvent.getEventTime(), actionMasked);
    }

    public final ExoPlayer e() {
        y yVar = this.C;
        if (yVar != null) {
            return yVar;
        }
        y yVarA = new j(getContext()).a();
        l lVar = yVarA.f37557o;
        d dVar = this.B;
        dVar.getClass();
        lVar.a(dVar);
        yVarA.o0(0);
        g1 g1Var = g1.f37368c;
        yVarA.w0();
        if (g1Var == null) {
            g1Var = g1.f37370e;
        }
        if (!yVarA.f37560p0.equals(g1Var)) {
            yVarA.f37560p0 = g1Var;
            yVarA.f37555n.f37326i.c(5, g1Var).b();
        }
        yVarA.w0();
        yVarA.t0(1, false);
        this.f33604c.setPlayer(yVarA);
        this.C = yVarA;
        w(false);
        v();
        return yVarA;
    }

    public final long f() {
        y yVar = this.C;
        if (yVar == null) {
            return Math.max(0L, this.F);
        }
        long jMax = Math.max(0L, yVar.Q());
        if (yVar.X() != 4) {
            return jMax;
        }
        long jV = yVar.V();
        return jV <= 0 ? Math.max(0L, jMax) : Math.max(0L, jV - 50);
    }

    public final long g() {
        y yVar = this.C;
        if (yVar != null) {
            long jV = yVar.V();
            if (jV > 0) {
                return jV;
            }
        }
        return 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        if (r17.D == null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(float r18, float r19, long r20, int r22) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r2 = r19
            r3 = r20
            boolean r5 = r1.J
            r10 = 7
            r10 = 0
            r11 = 0
            r13 = 5
            r13 = 0
            if (r5 != 0) goto Laa
            boolean r5 = r1.s()
            if (r5 != 0) goto L1a
            goto Laa
        L1a:
            if (r22 != 0) goto L46
            androidx.appcompat.widget.AppCompatImageButton r5 = r1.f33605d
            int r6 = r5.getVisibility()
            if (r6 == 0) goto L26
            r6 = r13
            goto L31
        L26:
            android.graphics.Rect r6 = r1.f33607f
            r5.getHitRect(r6)
            int r7 = (int) r0
            int r8 = (int) r2
            boolean r6 = r6.contains(r7, r8)
        L31:
            if (r6 == 0) goto L34
            goto L3e
        L34:
            boolean r5 = r17.k(r18, r19)
            if (r5 == 0) goto L3d
            androidx.appcompat.widget.AppCompatSeekBar r5 = r1.f33606e
            goto L3e
        L3d:
            r5 = r10
        L3e:
            r1.D = r5
            if (r5 != 0) goto L43
            goto L4a
        L43:
            r1.f33624r0 = r3
            goto L4b
        L46:
            android.view.View r5 = r1.D
            if (r5 != 0) goto L4b
        L4a:
            return r13
        L4b:
            android.view.View r14 = r1.D
            if (r14 != 0) goto L53
            r6 = r22
            r0 = r13
            goto L80
        L53:
            float r5 = r14.getX()
            float r7 = r0 - r5
            float r0 = r14.getY()
            float r8 = r2 - r0
            long r5 = r1.f33624r0
            int r0 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r0 <= 0) goto L66
            goto L6a
        L66:
            long r5 = java.lang.Math.max(r11, r3)
        L6a:
            long r2 = java.lang.Math.max(r5, r3)
            r9 = 1
            r9 = 0
            r15 = r5
            r4 = r2
            r2 = r15
            r6 = r22
            android.view.MotionEvent r2 = android.view.MotionEvent.obtain(r2, r4, r6, r7, r8, r9)
            boolean r0 = r14.dispatchTouchEvent(r2)     // Catch: java.lang.Throwable -> La5
            r2.recycle()
        L80:
            if (r6 != 0) goto L89
            if (r0 != 0) goto L89
            r1.D = r10
            r1.f33624r0 = r11
            return r13
        L89:
            if (r0 == 0) goto L96
            boolean r2 = r1.f33613l0
            if (r2 != 0) goto L96
            boolean r2 = r1.f33615m0
            if (r2 == 0) goto L96
            r1.q()
        L96:
            r2 = 7
            r2 = 1
            if (r6 == r2) goto La0
            r2 = 3
            r2 = 3
            if (r6 != r2) goto L9f
            goto La0
        L9f:
            return r0
        La0:
            r1.D = r10
            r1.f33624r0 = r11
            return r0
        La5:
            r0 = move-exception
            r2.recycle()
            throw r0
        Laa:
            r1.D = r10
            r1.f33624r0 = r11
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: ow.f.h(float, float, long, int):boolean");
    }

    public final boolean i() {
        if (this.C != null && this.E != null) {
            if (this.J) {
                return this.H;
            }
            if (!j()) {
                if (!s()) {
                    if (!this.f33621p0) {
                        if (this.D != null) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean j() {
        y yVar = this.C;
        if (yVar == null || yVar.X() == 4 || (!this.C.t() && !this.C.W())) {
            return false;
        }
        return true;
    }

    public final boolean k(float f10, float f11) {
        AppCompatSeekBar appCompatSeekBar = this.f33606e;
        if (appCompatSeekBar.getVisibility() != 0) {
            return false;
        }
        float x8 = f10 - appCompatSeekBar.getX();
        float y7 = f11 - appCompatSeekBar.getY();
        if (x8 >= 0.0f && x8 <= appCompatSeekBar.getWidth()) {
            if (Math.abs(y7 - (appCompatSeekBar.getHeight() / 2.0f)) <= this.f33640z0 / 2.0f) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(ExoPlayer exoPlayer, String str, long j11, boolean z5, boolean z11) {
        long jMax = Math.max(0L, j11);
        q qVar = new q();
        z3 z3Var = z3.f41363i;
        int i11 = f1.f41183c;
        w3 w3Var = w3.f41348e;
        List list = Collections.EMPTY_LIST;
        w3 w3Var2 = w3.f41348e;
        x xVar = new x();
        a0 a0Var = a0.f25441a;
        str.getClass();
        Uri uriI = this.f33603b.I(na.STATIC_FILE_TYPE_VIDEO, str);
        c0 c0Var = new c0(str, new w(qVar), uriI != null ? new z(uriI, null, null, list, w3Var2, -9223372036854775807L) : null, new k2.y(xVar), f0.B, a0Var);
        h1 h1Var = (h1) exoPlayer;
        h1Var.getClass();
        int i12 = f1.f41183c;
        d1 d1Var = new d1(c0Var);
        y yVar = (y) h1Var;
        yVar.w0();
        ArrayList arrayListI = yVar.I(d1Var);
        yVar.w0();
        yVar.l0(arrayListI, 0, jMax, false);
        ((y) exoPlayer).g0();
        this.E = str;
        this.f33630u0 = false;
        this.f33632v0 = false;
        this.f33634w0 = false;
        w(false);
        this.F = jMax;
        if (z11) {
            this.G = false;
            this.H = false;
        }
        this.I = z5;
        long jG = g();
        this.f33606e.setProgress(jG > 0 ? (int) ((Math.max(0L, Math.min(jMax, jG)) * 1000) / jG) : 0);
    }

    public final void m() {
        if (this.B0 != null && this.C != null && this.E != null && !this.J) {
            if (j()) {
                return;
            }
            Runnable runnable = this.B0;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void n() {
        removeCallbacks(this.f33608g);
        y yVar = this.C;
        if (yVar == null) {
            return;
        }
        yVar.i0(this.B);
        this.C.h0();
        this.C = null;
        this.f33604c.setPlayer(null);
        this.f33630u0 = false;
        this.f33632v0 = false;
        this.f33634w0 = false;
        w(false);
        v();
    }

    public final int o(int i11) {
        return Math.max(1, Math.round(i11 / this.f33636x0));
    }

    public final int p(int i11) {
        return Math.max(1, Math.round(i11 / this.f33638y0));
    }

    public final void q() {
        b bVar = this.f33609h;
        removeCallbacks(bVar);
        if (!this.f33613l0 && !this.J && !this.f33621p0 && this.f33615m0) {
            if (!this.f33617n0) {
            } else {
                postDelayed(bVar, 3000L);
            }
        }
    }

    public final void r(boolean z5) {
        if (!this.f33613l0) {
            if (this.f33615m0 == z5) {
                return;
            }
            this.f33615m0 = z5;
            v();
            q();
        }
    }

    public final boolean s() {
        if (this.J || !this.f33617n0 || (!this.f33613l0 && !this.f33615m0)) {
            return false;
        }
        return true;
    }

    public final void t() {
        b bVar = this.f33608g;
        removeCallbacks(bVar);
        if (this.q0 && this.C != null && !this.J) {
            post(bVar);
        }
    }

    public final void u() {
        int iMax;
        int iMax2;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = null;
        FrameLayout.LayoutParams layoutParams3 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams3 == null || (iMax = layoutParams3.width) <= 0) {
            iMax = Math.max(1, getWidth());
        }
        ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
        if (layoutParams4 instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams4;
        }
        if (layoutParams2 == null || (iMax2 = layoutParams2.height) <= 0) {
            iMax2 = Math.max(1, getHeight());
        }
        int iMax3 = Math.max(1, Math.round(iMax * this.f33636x0));
        int iMax4 = Math.max(1, Math.round(iMax2 * this.f33638y0));
        if (iMax <= 1 || iMax2 <= 1 || iMax3 <= 1 || iMax4 <= 1) {
            this.f33628t0 = true;
        }
        int i11 = this.f33627t;
        int i12 = this.f33610i;
        this.f33617n0 = iMax3 >= (i11 * 2) + i12 && iMax4 >= (i11 * 2) + i12;
        int iMax5 = Math.max(0, iMax3 - (this.f33623r * 2));
        float f10 = (i12 / 2.0f) + (iMax4 / 2.0f);
        int i13 = this.f33625s;
        int i14 = this.k;
        this.f33619o0 = this.f33617n0 && iMax5 >= this.f33616n && (((((float) ((iMax4 - i13) - i14)) - f10) > ((float) this.f33629u) ? 1 : ((((float) ((iMax4 - i13) - i14)) - f10) == ((float) this.f33629u) ? 0 : -1)) >= 0);
        int iMax6 = Math.max(0, Math.min(this.f33620p, Math.min(this.f33618o, iMax5)));
        int iO = o(i12);
        FrameLayout.LayoutParams layoutParams5 = this.f33635x;
        layoutParams5.width = iO;
        layoutParams5.height = p(i12);
        AppCompatImageButton appCompatImageButton = this.f33605d;
        appCompatImageButton.setLayoutParams(layoutParams5);
        int i15 = this.f33611j;
        appCompatImageButton.setPadding(o(i15), p(i15), o(i15), p(i15));
        int iP = p(i14);
        int iP2 = p(this.f33612l);
        this.f33640z0 = p(this.f33614m);
        int iMax7 = Math.max(1, o(iMax6));
        FrameLayout.LayoutParams layoutParams6 = this.f33637y;
        layoutParams6.width = iMax7;
        layoutParams6.height = iP;
        layoutParams6.bottomMargin = p(i13);
        AppCompatSeekBar appCompatSeekBar = this.f33606e;
        appCompatSeekBar.setLayoutParams(layoutParams6);
        int i16 = this.f33622q;
        int iO2 = o(i16);
        int iP3 = p(i16);
        GradientDrawable gradientDrawable = this.f33639z;
        gradientDrawable.setSize(iO2, iP3);
        appCompatSeekBar.setThumb(gradientDrawable);
        y(iP, iP2);
        v();
        q();
    }

    public final void v() {
        boolean z5 = false;
        boolean z11 = (this.C == null || this.E == null) ? false : true;
        boolean z12 = z11 && !this.f33632v0;
        boolean zS = s();
        boolean z13 = !this.f33628t0;
        this.f33628t0 = false;
        boolean z14 = zS && this.f33617n0;
        boolean z15 = zS && this.f33619o0;
        boolean z16 = z11 && z14;
        AppCompatImageButton appCompatImageButton = this.f33605d;
        appCompatImageButton.setEnabled(z16);
        if (z12 && z15) {
            z5 = true;
        }
        AppCompatSeekBar appCompatSeekBar = this.f33606e;
        appCompatSeekBar.setEnabled(z5);
        b(appCompatImageButton, z14, z13);
        b(appCompatSeekBar, z15, z13);
        appCompatImageButton.setImageResource((z12 && j()) ? R.drawable.ic_pause : R.drawable.ic_play_fill);
        x();
        w(true);
        boolean zI = i();
        if (this.D0 == zI) {
            return;
        }
        this.D0 = zI;
        Runnable runnable = this.C0;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void w(boolean z5) {
        boolean z11 = false;
        boolean z12 = (this.C == null || this.E == null || !this.f33630u0) ? false : true;
        PlayerView playerView = this.f33604c;
        if (playerView.getAlpha() > 0.01f) {
            z11 = true;
        }
        if (z12 == z11) {
            return;
        }
        float f10 = 0.0f;
        if (!z5) {
            playerView.animate().cancel();
            if (z12) {
                f10 = 1.0f;
            }
            playerView.setAlpha(f10);
            return;
        }
        playerView.animate().cancel();
        if (z12) {
            playerView.animate().alpha(1.0f).setDuration(120L).start();
        } else {
            playerView.animate().alpha(0.0f).setDuration(120L).start();
        }
    }

    public final void x() {
        if (this.f33621p0) {
            return;
        }
        long jG = g();
        y yVar = this.C;
        this.f33606e.setProgress(jG <= 0 ? 0 : (int) ((Math.max(0L, Math.min(yVar == null ? this.F : yVar.Q(), jG)) * 1000) / jG));
    }

    public final void y(int i11, int i12) {
        int iMax = Math.max(0, (i11 - i12) / 2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(this.f33633w);
        float f10 = i12 / 2.0f;
        gradientDrawable.setCornerRadius(f10);
        gradientDrawable.setSize(1, i12);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(this.f33631v);
        gradientDrawable2.setCornerRadius(f10);
        gradientDrawable2.setSize(1, i12);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, new ClipDrawable(gradientDrawable2, 8388611, 1)});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.progress);
        layerDrawable.setLayerInset(0, 0, iMax, 0, iMax);
        layerDrawable.setLayerInset(1, 0, iMax, 0, iMax);
        this.f33606e.setProgressDrawable(layerDrawable);
    }
}
