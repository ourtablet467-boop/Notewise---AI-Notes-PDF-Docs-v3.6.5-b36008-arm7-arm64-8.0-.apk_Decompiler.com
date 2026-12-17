package qn;

import io.ably.lib.realtime.ChannelState;
import io.ably.lib.types.PresenceMessage;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f36837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f36838b;

    static {
        int[] iArr = new int[ChannelState.values().length];
        f36838b = iArr;
        try {
            iArr[ChannelState.initialized.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f36838b[ChannelState.attaching.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f36838b[ChannelState.attached.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f36838b[ChannelState.detaching.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f36838b[ChannelState.detached.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f36838b[ChannelState.failed.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f36838b[ChannelState.suspended.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        int[] iArr2 = new int[PresenceMessage.Action.values().length];
        f36837a = iArr2;
        try {
            iArr2[PresenceMessage.Action.enter.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f36837a[PresenceMessage.Action.update.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f36837a[PresenceMessage.Action.absent.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f36837a[PresenceMessage.Action.present.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f36837a[PresenceMessage.Action.leave.ordinal()] = 5;
        } catch (NoSuchFieldError unused12) {
        }
    }
}
