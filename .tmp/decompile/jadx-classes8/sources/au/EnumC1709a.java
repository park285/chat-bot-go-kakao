package au;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: au.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lau/a;", "", "", "text", "message", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getMessage", "NotifyExpiringMedia", "BadgeN", "ClearCollectTime", "ClearNotificationTime", "ShowInfo", "TargetUser", "UnTargetUser", "CollectLog", "DeleteAllAlarmLog", "DeletePreference", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnumC1709a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC1709a[] $VALUES;
    private final String message;
    private final String text;
    public static final EnumC1709a NotifyExpiringMedia = new EnumC1709a("NotifyExpiringMedia", 0, "알람 강제 전송", null, 2, null);
    public static final EnumC1709a BadgeN = new EnumC1709a("BadgeN", 1, "N뱃지 달기", null, 2, null);
    public static final EnumC1709a ClearCollectTime = new EnumC1709a("ClearCollectTime", 2, "수집 시간 초기화.", "초기화 되었습니다.");
    public static final EnumC1709a ClearNotificationTime = new EnumC1709a("ClearNotificationTime", 3, "알람 시간 초기화.", "초기화 되었습니다.");
    public static final EnumC1709a ShowInfo = new EnumC1709a("ShowInfo", 4, "공지 정보 표시", "공지가 생겼습니다.");
    public static final EnumC1709a TargetUser = new EnumC1709a("TargetUser", 5, "타겟 유저 설정하기", "타겟 유저로 설정되었습니다.");
    public static final EnumC1709a UnTargetUser = new EnumC1709a("UnTargetUser", 6, "타겟 유저 해제", "타겟 유저가 해제되었습니다.");
    public static final EnumC1709a CollectLog = new EnumC1709a("CollectLog", 7, "수집 로그 표시", "수집 로그가 표시됩니다.");
    public static final EnumC1709a DeleteAllAlarmLog = new EnumC1709a("DeleteAllAlarmLog", 8, "모든 알람 로그 삭제", "모든 알람 로그가 삭제되었습니다.");
    public static final EnumC1709a DeletePreference = new EnumC1709a("DeletePreference", 9, "모든 설정 삭제", "캐시+디비가 삭제되었습니다.");

    private static final /* synthetic */ EnumC1709a[] $values() {
        return new EnumC1709a[]{NotifyExpiringMedia, BadgeN, ClearCollectTime, ClearNotificationTime, ShowInfo, TargetUser, UnTargetUser, CollectLog, DeleteAllAlarmLog, DeletePreference};
    }

    static {
        EnumC1709a[] enumC1709aArr$values = $values();
        $VALUES = enumC1709aArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC1709aArr$values);
    }

    private EnumC1709a(String str, int i, String str2, String str3) {
        this.text = str2;
        this.message = str3;
    }

    public static EnumEntries<EnumC1709a> getEntries() {
        return $ENTRIES;
    }

    public static EnumC1709a valueOf(String str) {
        return (EnumC1709a) Enum.valueOf(EnumC1709a.class, str);
    }

    public static EnumC1709a[] values() {
        return (EnumC1709a[]) $VALUES.clone();
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getText() {
        return this.text;
    }

    public /* synthetic */ EnumC1709a(String str, int i, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, str2, (i2 & 2) != 0 ? null : str3);
    }
}
