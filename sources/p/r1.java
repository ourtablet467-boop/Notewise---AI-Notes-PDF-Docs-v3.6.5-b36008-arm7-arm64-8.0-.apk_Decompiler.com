package p;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class r1 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f33947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f33950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q1 f33951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public q1 f33952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f33953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f33955j = new int[2];

    public r1(View view) {
        this.f33950e = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f33947b = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f33948c = tapTimeout;
        this.f33949d = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        q1 q1Var = this.f33952g;
        View view = this.f33950e;
        if (q1Var != null) {
            view.removeCallbacks(q1Var);
        }
        q1 q1Var2 = this.f33951f;
        if (q1Var2 != null) {
            view.removeCallbacks(q1Var2);
        }
    }

    public abstract o.a0 b();

    public abstract boolean c();

    public boolean d() {
        o.a0 a0VarB = b();
        if (a0VarB != null && a0VarB.a()) {
            a0VarB.dismiss();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0122  */
    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z5;
        o1 o1VarI;
        boolean z11 = this.f33953h;
        View view2 = this.f33950e;
        if (z11) {
            o.a0 a0VarB = b();
            if (a0VarB != null && a0VarB.a() && (o1VarI = a0VarB.i()) != null && o1VarI.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f33955j;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                o1VarI.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = o1VarI.b(motionEventObtainNoHistory, this.f33954i);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z12 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (!zB || !z12) {
                    if (!d()) {
                        z5 = false;
                    }
                }
            } else if (!d()) {
                z5 = false;
            }
            z5 = true;
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 != 0) {
                    if (actionMasked2 == 1) {
                        a();
                    } else if (actionMasked2 == 2) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.f33954i);
                        if (iFindPointerIndex >= 0) {
                            float x8 = motionEvent.getX(iFindPointerIndex);
                            float y7 = motionEvent.getY(iFindPointerIndex);
                            float f10 = this.f33947b;
                            float f11 = -f10;
                            if (x8 < f11 || y7 < f11 || x8 >= (view2.getRight() - view2.getLeft()) + f10 || y7 >= (view2.getBottom() - view2.getTop()) + f10) {
                                a();
                                view2.getParent().requestDisallowInterceptTouchEvent(true);
                                if (c()) {
                                    z5 = true;
                                }
                            }
                        }
                    } else if (actionMasked2 == 3) {
                        a();
                    }
                    if (z5) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        view2.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                } else {
                    this.f33954i = motionEvent.getPointerId(0);
                    if (this.f33951f == null) {
                        this.f33951f = new q1(this, 0);
                    }
                    view2.postDelayed(this.f33951f, this.f33948c);
                    if (this.f33952g == null) {
                        this.f33952g = new q1(this, 1);
                    }
                    view2.postDelayed(this.f33952g, this.f33949d);
                }
            }
            z5 = false;
            if (z5) {
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain2);
                motionEventObtain2.recycle();
            }
        }
        this.f33953h = z5;
        return z5 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f33953h = false;
        this.f33954i = -1;
        q1 q1Var = this.f33951f;
        if (q1Var != null) {
            this.f33950e.removeCallbacks(q1Var);
        }
    }
}
