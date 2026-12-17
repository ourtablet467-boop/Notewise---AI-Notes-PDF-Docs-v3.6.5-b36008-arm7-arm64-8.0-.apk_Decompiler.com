package w5;

import android.animation.Animator;
import android.animation.AnimatorSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static long a(Animator animator) {
        return animator.getTotalDuration();
    }

    public static void b(Animator animator, long j11) {
        ((AnimatorSet) animator).setCurrentPlayTime(j11);
    }
}
