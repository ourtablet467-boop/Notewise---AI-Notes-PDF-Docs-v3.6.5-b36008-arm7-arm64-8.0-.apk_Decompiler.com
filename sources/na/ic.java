package na;

import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public enum ic implements h {
    NO_ERROR(0),
    /* JADX INFO: Fake field, exist only in values array */
    INCOMPATIBLE_INPUT(1),
    /* JADX INFO: Fake field, exist only in values array */
    INCOMPATIBLE_OUTPUT(2),
    /* JADX INFO: Fake field, exist only in values array */
    INCOMPATIBLE_TFLITE_VERSION(3),
    /* JADX INFO: Fake field, exist only in values array */
    MISSING_OP(4),
    /* JADX INFO: Fake field, exist only in values array */
    DATA_TYPE_ERROR(6),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(7),
    /* JADX INFO: Fake field, exist only in values array */
    TFLITE_UNKNOWN_ERROR(8),
    /* JADX INFO: Fake field, exist only in values array */
    MEDIAPIPE_ERROR(9),
    /* JADX INFO: Fake field, exist only in values array */
    TIME_OUT_FETCHING_MODEL_METADATA(5),
    /* JADX INFO: Fake field, exist only in values array */
    MODEL_NOT_DOWNLOADED(100),
    /* JADX INFO: Fake field, exist only in values array */
    URI_EXPIRED(com.huawei.hms.network.embedded.a1.f11732q),
    /* JADX INFO: Fake field, exist only in values array */
    NO_NETWORK_CONNECTION(102),
    /* JADX INFO: Fake field, exist only in values array */
    METERED_NETWORK(103),
    /* JADX INFO: Fake field, exist only in values array */
    DOWNLOAD_FAILED(104),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(105),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(106),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(107),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(108),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(109),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(110),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(111),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(112),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(113),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(114),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(115),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(116),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(RCHTTPStatusCodes.CREATED),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(202),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(203),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(204),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(205),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(206),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(207),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(301),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(302),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(303),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(RCHTTPStatusCodes.NOT_MODIFIED),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(305),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(400),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(401),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(402),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(403),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(404),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(405),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(406),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(407),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(500),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(501),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(com.huawei.hms.network.embedded.q0.f13307q),
    CANCELLED(601),
    GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD(602),
    LOW_MEMORY(603),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(700),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(701),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(702),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(703),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(704),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(705),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(706),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(707),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(708),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(709),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(710),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(711),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(712),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(713),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(714),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(715),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(716),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(717),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(718),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(719),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(720),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(721),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(722),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(723),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(724),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(725),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(726),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(727),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(728),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_PER_DEVICE_BATTERY_USE_QUOTA_EXCEEDED(729),
    /* JADX INFO: Fake field, exist only in values array */
    SAPI_BACKGROUND_USE_BLOCKED(730),
    UNKNOWN_ERROR(9999);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30199b;

    ic(int i11) {
        this.f30199b = i11;
    }

    @Override // na.h
    public final int zza() {
        return this.f30199b;
    }
}
