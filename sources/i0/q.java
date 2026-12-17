package i0;

import android.media.AudioAttributes;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static AudioAttributes a(AudioAttributes.Builder builder) {
        return builder.build();
    }

    public static AudioAttributes.Builder b() {
        return new AudioAttributes.Builder();
    }

    public static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i11) {
        return builder.setContentType(i11);
    }

    public static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i11) {
        return builder.setUsage(i11);
    }
}
