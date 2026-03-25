package Hq;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BreweryTalkStatus.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b<\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=¨\u0006>"}, d2 = {"LHq/a;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", "a", "UNDEFINED", "INVALID_TOKEN", "MO_VALIDATION_TIMEOUT", "MO_INVALID_MESSAGE", "MO_NOT_YET_RECEIVED", "VOICE_CALL_ONLY_FOR_ACCESSIBILITY_ARS", "KACCOUNT_SIGNUP_REQUIRED", "PENALTY_ERROR", "SUSPECTED_IMPOSTOR", "SMART_SWITCH_GENERAL_ERROR", "SMART_SWITCH_LOGIN_LIMIT_ERROR", "MEMORIAL_USER", "UPGRADE_REQUIRED", "AUTHENTICATION_REQUIRED", "BLOCKED", "PHONE_NUMBER_CHANGED", "AUTHENTICATION_REQUIRED_BY_SUSPENDED", "TOKEN_REFRESH_REQUIRED", "RESET_STEP", "INVALID_PHONE_NUMBER", "NOT_SEND", "ERROR", "GENERAL_NOT_FOUND", "BAD_REQUEST", "LOGIN_DENIED_BY_MAIN_DEVICE", "MAIN_DEVICE_LOGIN_AUTHORIZATION_REQUIRED", "DEVICE_NOT_ALLOWLISTED", "NEED_ACCOUNT_TERMS_USER", "EXCEED_PASSCODE_LIMIT", "PASSCODE_INCORRECT", "PASSCODE_NOT_FOUND", "NEED_DEVICE_UPDATE", "EXCEED_DEVICE_AUTH_LIMIT", "ANOTHER_DEVICE_LOGGED_IN", "NEED_DEVICE_AUTH", "EXCEED_REQUEST_LIMIT_WITHOUT_TOKEN", "EXCEED_SMS_REQUEST_LIMIT", "WRONG_PASSCODE", "TOO_FREQUENT_REQUEST", "SUCCESS", "MISMATCH_PASSWORD", "EXCEED_LOGIN_LIMIT", "DORMANT_ACCOUNT", "RESTRICTED_KACCOUNT", "NOT_VERIFIED_EMAIL", "UNKNOWN_PSTN_STATUS", "NEED_MO_AUTH", "NEED_PROTECTOR_AGREE", "SUCCESS_WITH_DEVICE_CHANGED", "SUCCESS_SAME_USER", "UNKNOWN_ERROR", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int value;
    public static final a UNDEFINED = new a("UNDEFINED", 0, -999999);
    public static final a INVALID_TOKEN = new a("INVALID_TOKEN", 1, -100002);
    public static final a MO_VALIDATION_TIMEOUT = new a("MO_VALIDATION_TIMEOUT", 2, -77793);
    public static final a MO_INVALID_MESSAGE = new a("MO_INVALID_MESSAGE", 3, -77792);
    public static final a MO_NOT_YET_RECEIVED = new a("MO_NOT_YET_RECEIVED", 4, -77791);
    public static final a VOICE_CALL_ONLY_FOR_ACCESSIBILITY_ARS = new a("VOICE_CALL_ONLY_FOR_ACCESSIBILITY_ARS", 5, -10003);
    public static final a KACCOUNT_SIGNUP_REQUIRED = new a("KACCOUNT_SIGNUP_REQUIRED", 6, -7565);
    public static final a PENALTY_ERROR = new a("PENALTY_ERROR", 7, -7002);
    public static final a SUSPECTED_IMPOSTOR = new a("SUSPECTED_IMPOSTOR", 8, -4247);
    public static final a SMART_SWITCH_GENERAL_ERROR = new a("SMART_SWITCH_GENERAL_ERROR", 9, -1041);
    public static final a SMART_SWITCH_LOGIN_LIMIT_ERROR = new a("SMART_SWITCH_LOGIN_LIMIT_ERROR", 10, -1040);
    public static final a MEMORIAL_USER = new a("MEMORIAL_USER", 11, -1030);
    public static final a UPGRADE_REQUIRED = new a("UPGRADE_REQUIRED", 12, -999);
    public static final a AUTHENTICATION_REQUIRED = new a("AUTHENTICATION_REQUIRED", 13, -998);
    public static final a BLOCKED = new a("BLOCKED", 14, -997);
    public static final a PHONE_NUMBER_CHANGED = new a("PHONE_NUMBER_CHANGED", 15, -995);
    public static final a AUTHENTICATION_REQUIRED_BY_SUSPENDED = new a("AUTHENTICATION_REQUIRED_BY_SUSPENDED", 16, -993);
    public static final a TOKEN_REFRESH_REQUIRED = new a("TOKEN_REFRESH_REQUIRED", 17, -950);
    public static final a RESET_STEP = new a("RESET_STEP", 18, -940);
    public static final a INVALID_PHONE_NUMBER = new a("INVALID_PHONE_NUMBER", 19, -502);
    public static final a NOT_SEND = new a("NOT_SEND", 20, -501);
    public static final a ERROR = new a("ERROR", 21, -500);
    public static final a GENERAL_NOT_FOUND = new a("GENERAL_NOT_FOUND", 22, -404);
    public static final a BAD_REQUEST = new a("BAD_REQUEST", 23, -400);
    public static final a LOGIN_DENIED_BY_MAIN_DEVICE = new a("LOGIN_DENIED_BY_MAIN_DEVICE", 24, -151);
    public static final a MAIN_DEVICE_LOGIN_AUTHORIZATION_REQUIRED = new a("MAIN_DEVICE_LOGIN_AUTHORIZATION_REQUIRED", 25, -150);
    public static final a DEVICE_NOT_ALLOWLISTED = new a("DEVICE_NOT_ALLOWLISTED", 26, -132);
    public static final a NEED_ACCOUNT_TERMS_USER = new a("NEED_ACCOUNT_TERMS_USER", 27, -126);
    public static final a EXCEED_PASSCODE_LIMIT = new a("EXCEED_PASSCODE_LIMIT", 28, -112);
    public static final a PASSCODE_INCORRECT = new a("PASSCODE_INCORRECT", 29, -111);
    public static final a PASSCODE_NOT_FOUND = new a("PASSCODE_NOT_FOUND", 30, -110);
    public static final a NEED_DEVICE_UPDATE = new a("NEED_DEVICE_UPDATE", 31, -103);
    public static final a EXCEED_DEVICE_AUTH_LIMIT = new a("EXCEED_DEVICE_AUTH_LIMIT", 32, -102);
    public static final a ANOTHER_DEVICE_LOGGED_IN = new a("ANOTHER_DEVICE_LOGGED_IN", 33, -101);
    public static final a NEED_DEVICE_AUTH = new a("NEED_DEVICE_AUTH", 34, -100);
    public static final a EXCEED_REQUEST_LIMIT_WITHOUT_TOKEN = new a("EXCEED_REQUEST_LIMIT_WITHOUT_TOKEN", 35, -34);
    public static final a EXCEED_SMS_REQUEST_LIMIT = new a("EXCEED_SMS_REQUEST_LIMIT", 36, -32);
    public static final a WRONG_PASSCODE = new a("WRONG_PASSCODE", 37, -31);
    public static final a TOO_FREQUENT_REQUEST = new a("TOO_FREQUENT_REQUEST", 38, -30);
    public static final a SUCCESS = new a("SUCCESS", 39, 0);
    public static final a MISMATCH_PASSWORD = new a("MISMATCH_PASSWORD", 40, 12);
    public static final a EXCEED_LOGIN_LIMIT = new a("EXCEED_LOGIN_LIMIT", 41, 13);
    public static final a DORMANT_ACCOUNT = new a("DORMANT_ACCOUNT", 42, 26);
    public static final a RESTRICTED_KACCOUNT = new a("RESTRICTED_KACCOUNT", 43, 27);
    public static final a NOT_VERIFIED_EMAIL = new a("NOT_VERIFIED_EMAIL", 44, 31);
    public static final a UNKNOWN_PSTN_STATUS = new a("UNKNOWN_PSTN_STATUS", 45, 99);
    public static final a NEED_MO_AUTH = new a("NEED_MO_AUTH", 46, 7779);
    public static final a NEED_PROTECTOR_AGREE = new a("NEED_PROTECTOR_AGREE", 47, -991);
    public static final a SUCCESS_WITH_DEVICE_CHANGED = new a("SUCCESS_WITH_DEVICE_CHANGED", 48, 11);
    public static final a SUCCESS_SAME_USER = new a("SUCCESS_SAME_USER", 49, 100);
    public static final a UNKNOWN_ERROR = new a("UNKNOWN_ERROR", 50, 500);

    /* JADX INFO: renamed from: Hq.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: BreweryTalkStatus.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LHq/a$a;", "", "<init>", "()V", "", "value", "LHq/a;", "a", "(I)LHq/a;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(int value) {
            Object next;
            Iterator it = a.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((a) next).getValue() == value) {
                    break;
                }
            }
            a aVar = (a) next;
            return aVar == null ? a.UNDEFINED : aVar;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ a[] $values() {
        return new a[]{UNDEFINED, INVALID_TOKEN, MO_VALIDATION_TIMEOUT, MO_INVALID_MESSAGE, MO_NOT_YET_RECEIVED, VOICE_CALL_ONLY_FOR_ACCESSIBILITY_ARS, KACCOUNT_SIGNUP_REQUIRED, PENALTY_ERROR, SUSPECTED_IMPOSTOR, SMART_SWITCH_GENERAL_ERROR, SMART_SWITCH_LOGIN_LIMIT_ERROR, MEMORIAL_USER, UPGRADE_REQUIRED, AUTHENTICATION_REQUIRED, BLOCKED, PHONE_NUMBER_CHANGED, AUTHENTICATION_REQUIRED_BY_SUSPENDED, TOKEN_REFRESH_REQUIRED, RESET_STEP, INVALID_PHONE_NUMBER, NOT_SEND, ERROR, GENERAL_NOT_FOUND, BAD_REQUEST, LOGIN_DENIED_BY_MAIN_DEVICE, MAIN_DEVICE_LOGIN_AUTHORIZATION_REQUIRED, DEVICE_NOT_ALLOWLISTED, NEED_ACCOUNT_TERMS_USER, EXCEED_PASSCODE_LIMIT, PASSCODE_INCORRECT, PASSCODE_NOT_FOUND, NEED_DEVICE_UPDATE, EXCEED_DEVICE_AUTH_LIMIT, ANOTHER_DEVICE_LOGGED_IN, NEED_DEVICE_AUTH, EXCEED_REQUEST_LIMIT_WITHOUT_TOKEN, EXCEED_SMS_REQUEST_LIMIT, WRONG_PASSCODE, TOO_FREQUENT_REQUEST, SUCCESS, MISMATCH_PASSWORD, EXCEED_LOGIN_LIMIT, DORMANT_ACCOUNT, RESTRICTED_KACCOUNT, NOT_VERIFIED_EMAIL, UNKNOWN_PSTN_STATUS, NEED_MO_AUTH, NEED_PROTECTOR_AGREE, SUCCESS_WITH_DEVICE_CHANGED, SUCCESS_SAME_USER, UNKNOWN_ERROR};
    }

    static {
        a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        INSTANCE = new Companion(null);
    }

    private a(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
